package io.github.rubybuildsdev.rustclip

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

/** Persists and applies an optional in-app language override ("system", "en", or "in"). */
object AppLocale {
    private const val PREFS = "rustclip_prefs"
    private const val KEY = "language"

    fun get(context: Context): String =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, "system") ?: "system"

    fun set(context: Context, tag: String) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY, tag).apply()
    }

    fun wrap(base: Context): Context {
        val tag = get(base)
        if (tag == "system") return base
        val locale = Locale(tag)
        Locale.setDefault(locale)
        val config = Configuration(base.resources.configuration)
        config.setLocale(locale)
        return base.createConfigurationContext(config)
    }
}
