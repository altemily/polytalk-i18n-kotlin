package com.ariane.polytalk

import java.util.Locale
import java.util.Properties
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class MessagesTest {
    @Test
    fun loadsAllRegionalBundlesWithAccents() {
        val expected = mapOf(
            Language.PORTUGUESE to "Este é um exemplo de internacionalização em Kotlin.",
            Language.ENGLISH to "This is an example of internationalization in Kotlin.",
            Language.SPANISH to "Este es un ejemplo de internacionalización en Kotlin."
        )
        for ((language, message) in expected) {
            val bundle = Messages.forLanguage(language)
            assertEquals(language.locale, bundle.locale)
            assertEquals(message, bundle.getString("app.message"))
        }
    }

    @Test
    fun loadsCompleteRootBundle() {
        val root = Messages.root()
        assertEquals(Locale.ROOT, root.locale)
        assertEquals("Bem-vindo ao PolyTalk!", root.getString("app.welcome"))
        assertEquals(requiredKeys, root.keySet())
    }

    @Test
    fun allFilesDeclareTheSameKeysWithoutInheritance() {
        val suffixes = listOf("") + Language.entries.map { "_${it.locale.toLanguageTag().replace('-', '_')}" }
        for (suffix in suffixes) {
            val name = "/messages$suffix.properties"
            val stream = assertNotNull(javaClass.getResourceAsStream(name), name)
            val properties = Properties()
            stream.bufferedReader(Charsets.UTF_8).use { properties.load(it) }
            assertEquals(requiredKeys, properties.stringPropertyNames(), name)
        }
    }

    private val requiredKeys = setOf(
        "app.welcome", "app.chooseLanguage", "app.option1", "app.option2",
        "app.option3", "app.message", "app.prompt", "app.invalidInput"
    )
}
