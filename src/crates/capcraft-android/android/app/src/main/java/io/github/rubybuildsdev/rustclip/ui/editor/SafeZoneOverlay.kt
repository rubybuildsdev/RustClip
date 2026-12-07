package io.github.rubybuildsdev.rustclip.ui.editor

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.rubybuildsdev.rustclip.ui.Type

/** Platform safe-zone guide drawn over the editor preview only (never exported). */
enum class SafeZoneLayout(val shortTag: String) {
    Off(""),
    TikTok("TT"),
    InstagramReels("IG"),
    YouTubeShorts("YT"),
}

@Composable
fun SafeZoneOverlay(layout: SafeZoneLayout, modifier: Modifier = Modifier) {
    if (layout == SafeZoneLayout.Off) return
    val badge = when (layout) {
        SafeZoneLayout.Off -> ""
        SafeZoneLayout.TikTok -> "TikTok"
        SafeZoneLayout.InstagramReels -> "Reels"
        SafeZoneLayout.YouTubeShorts -> "Shorts"
    }
    Box(modifier) {
        Canvas(Modifier.matchParentSize()) {
            val w = size.width
            val h = size.height
            val shade = Color(0x52000000)
            val uiPill = Color(0x66FFFFFF)
            val uiOutline = Color(0x99FFFFFF)
            val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)

            val topFrac: Float
            val bottomFrac: Float
            val rightFrac: Float
            val rightTopFrac: Float
            val rightButtons: Int
            when (layout) {
                SafeZoneLayout.TikTok -> {
                    topFrac = 0.10f
                    bottomFrac = 0.21f
                    rightFrac = 0.16f
                    rightTopFrac = 0.42f
                    rightButtons = 5
                }
                SafeZoneLayout.InstagramReels -> {
                    topFrac = 0.10f
                    bottomFrac = 0.19f
                    rightFrac = 0.15f
                    rightTopFrac = 0.50f
                    rightButtons = 4
                }
                SafeZoneLayout.YouTubeShorts -> {
                    topFrac = 0.10f
                    bottomFrac = 0.19f
                    rightFrac = 0.15f
                    rightTopFrac = 0.45f
                    rightButtons = 5
                }
                SafeZoneLayout.Off -> return@Canvas
            }

            val topH = h * topFrac
            val botH = h * bottomFrac
            val rightW = w * rightFrac
            val safeBottom = h - botH

            // Shaded UI obstruction zones (top, bottom, right action column)
            drawRect(shade, Offset(0f, 0f), Size(w, topH))
            drawRect(shade, Offset(0f, safeBottom), Size(w, botH))
            drawRect(shade, Offset(w - rightW, topH), Size(rightW, safeBottom - topH))

            // Dashed safe-zone rectangle
            val safeLeft = w * 0.04f
            val safeRight = w - rightW
            drawRect(
                color = Color(0xCCFFD54F),
                topLeft = Offset(safeLeft, topH),
                size = Size((safeRight - safeLeft).coerceAtLeast(1f), (safeBottom - topH).coerceAtLeast(1f)),
                style = Stroke(width = 1.5.dp.toPx(), pathEffect = dash),
            )

            // Right-side platform action icons silhouette
            val colX = w - rightW * 0.5f
            val btnStart = h * rightTopFrac
            val btnEnd = safeBottom - h * 0.03f
            val step = ((btnEnd - btnStart) / rightButtons.coerceAtLeast(1)).coerceAtLeast(12f)
            val radius = (rightW * 0.24f).coerceIn(5.dp.toPx(), 13.dp.toPx())
            for (i in 0 until rightButtons) {
                val cy = btnStart + step * (i + 0.5f)
                drawCircle(uiPill, radius = radius, center = Offset(colX, cy))
                drawCircle(uiOutline, radius = radius, center = Offset(colX, cy), style = Stroke(1.dp.toPx()))
            }

            // Bottom username / caption / audio silhouette bars
            val padX = w * 0.05f
            val barW1 = (w - rightW - padX * 1.5f) * 0.52f
            val barW2 = (w - rightW - padX * 1.5f) * 0.85f
            val barW3 = (w - rightW - padX * 1.5f) * 0.65f
            val barH = (h * 0.016f).coerceIn(4.dp.toPx(), 8.dp.toPx())
            val r = CornerRadius(barH / 2f, barH / 2f)
            drawRoundRect(uiPill, Offset(padX, safeBottom + botH * 0.18f), Size(barW1.coerceAtLeast(1f), barH), r)
            drawRoundRect(uiPill, Offset(padX, safeBottom + botH * 0.42f), Size(barW2.coerceAtLeast(1f), barH), r)
            drawRoundRect(uiPill, Offset(padX, safeBottom + botH * 0.66f), Size(barW3.coerceAtLeast(1f), barH), r)
        }
        Text(
            badge,
            style = Type.Small.copy(color = Color(0xFFFFD54F), fontSize = 10.sp),
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(6.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xAA000000))
                .padding(horizontal = 6.dp, vertical = 2.dp),
        )
    }
}
