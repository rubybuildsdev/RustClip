package io.github.rubybuildsdev.rustclip.engine

import android.content.Context
import android.net.Uri
import android.os.Handler
import android.os.Looper
import androidx.annotation.OptIn
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.util.UnstableApi
import androidx.media3.effect.Presentation
import androidx.media3.transformer.Composition
import androidx.media3.transformer.EditedMediaItem
import androidx.media3.transformer.Effects
import androidx.media3.transformer.ExportException
import androidx.media3.transformer.ExportResult
import androidx.media3.transformer.ProgressHolder
import androidx.media3.transformer.Transformer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

object VideoTranscoder {
    @OptIn(UnstableApi::class)
    suspend fun transcodeTo1080p(
        context: Context,
        source: File,
        target: File,
        onProgress: (Int) -> Unit,
    ) = withContext(Dispatchers.Main.immediate) {
        target.parentFile?.mkdirs()
        val partFile = File(target.parentFile ?: context.cacheDir, "${target.nameWithoutExtension}.part.mp4")
        partFile.delete()
        val handler = Handler(Looper.getMainLooper())
        val progressHolder = ProgressHolder()

        suspendCancellableCoroutine<Unit> { cont ->
            val listener = object : Transformer.Listener {
                override fun onCompleted(composition: Composition, exportResult: ExportResult) {
                    handler.removeCallbacksAndMessages(null)
                    if (!cont.isActive) {
                        partFile.delete()
                        return
                    }
                    try {
                        if (target.exists()) target.delete()
                        if (!partFile.renameTo(target)) {
                            partFile.copyTo(target, overwrite = true)
                            partFile.delete()
                        }
                        onProgress(100)
                        cont.resume(Unit)
                    } catch (e: Throwable) {
                        partFile.delete()
                        cont.resumeWithException(e)
                    }
                }

                override fun onError(
                    composition: Composition,
                    exportResult: ExportResult,
                    exportException: ExportException,
                ) {
                    handler.removeCallbacksAndMessages(null)
                    partFile.delete()
                    if (cont.isActive) {
                        cont.resumeWithException(exportException)
                    }
                }
            }

            val transformer = Transformer.Builder(context.applicationContext)
                .setVideoMimeType(MimeTypes.VIDEO_H264)
                .setLooper(Looper.getMainLooper())
                .addListener(listener)
                .build()

            val editedItem = EditedMediaItem.Builder(MediaItem.fromUri(Uri.fromFile(source)))
                .setEffects(Effects(emptyList(), listOf(Presentation.createForShortSide(1080))))
                .build()

            val pollTask = object : Runnable {
                override fun run() {
                    if (!cont.isActive) return
                    val state = transformer.getProgress(progressHolder)
                    if (state == Transformer.PROGRESS_STATE_AVAILABLE) {
                        onProgress(progressHolder.progress.coerceIn(1, 99))
                    }
                    handler.postDelayed(this, 150L)
                }
            }

            cont.invokeOnCancellation {
                handler.removeCallbacksAndMessages(null)
                runCatching { transformer.cancel() }
                partFile.delete()
            }

            onProgress(1)
            try {
                transformer.start(editedItem, partFile.absolutePath)
                handler.postDelayed(pollTask, 150L)
            } catch (e: Throwable) {
                handler.removeCallbacksAndMessages(null)
                partFile.delete()
                if (cont.isActive) {
                    cont.resumeWithException(e)
                }
            }
        }
    }
}
