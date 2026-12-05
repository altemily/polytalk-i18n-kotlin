package com.ariane.polytalk

import java.util.Locale
import java.util.ResourceBundle

object Messages {
    private val control = ResourceBundle.Control.getNoFallbackControl(
        ResourceBundle.Control.FORMAT_PROPERTIES
    )

    fun forLanguage(language: Language): ResourceBundle = load(language.locale)

    fun forLocale(locale: Locale): ResourceBundle = forLanguage(Language.fromLocale(locale))

    fun root(): ResourceBundle = load(Locale.ROOT)

    private fun load(locale: Locale): ResourceBundle =
        ResourceBundle.getBundle("messages", locale, control)
}
