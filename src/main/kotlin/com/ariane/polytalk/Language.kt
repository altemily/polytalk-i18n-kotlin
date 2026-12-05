package com.ariane.polytalk

import java.util.Locale

enum class Language(val option: String, val locale: Locale) {
    PORTUGUESE("1", Locale.of("pt", "BR")),
    ENGLISH("2", Locale.of("en", "US")),
    SPANISH("3", Locale.of("es", "ES"));

    companion object {
        val fallback: Language = PORTUGUESE

        fun fromInput(input: String?): Language? {
            val option = input?.trim()
            return entries.firstOrNull { it.option == option }
        }

        fun fromLocale(locale: Locale): Language =
            entries.firstOrNull { it.locale == locale.stripExtensions() } ?: fallback
    }
}
