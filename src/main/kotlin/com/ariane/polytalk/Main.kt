package com.ariane.polytalk

fun main() = runCli(::readlnOrNull, ::print)

internal fun runCli(readInput: () -> String?, write: (String) -> Unit) {
    val newline = System.lineSeparator()
    fun line(text: String = "") = write(text + newline)

    val menu = Messages.root()
    line(menu.getString("app.chooseLanguage"))
    for (language in Language.entries) {
        line(Messages.forLanguage(language).getString("app.option${language.option}"))
    }
    write(menu.getString("app.prompt") + " ")

    val selected = Language.fromInput(readInput())
    val messages = Messages.forLanguage(selected ?: Language.fallback)
    if (selected == null) {
        line(messages.getString("app.invalidInput"))
    }

    line()
    line(messages.getString("app.welcome"))
    line(messages.getString("app.message"))
}
