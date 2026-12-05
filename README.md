# PolyTalk

PolyTalk is a small Kotlin/JVM command-line application that demonstrates internationalization with Java's `ResourceBundle`. Its goal is to show how to keep translated text separate from application logic and make language selection and fallback predictable and testable.

## Features and languages

The application displays a multilingual menu, accepts one language choice, and prints a localized greeting and description.

| Menu option | Language | Locale |
| --- | --- | --- |
| 1 | Brazilian Portuguese | `pt-BR` |
| 2 | US English | `en-US` |
| 3 | Spanish (Spain) | `es-ES` |

Invalid or blank input and end-of-file display a notice and continue in Brazilian Portuguese.

## Stack and requirements

- Kotlin/JVM 2.5.0 with Java 25 toolchain and JVM target.
- Gradle 9.8.1 via the checked-in Gradle Wrapper.
- Java `Locale` and `ResourceBundle` with UTF-8 properties files.
- Kotlin Test with JUnit Jupiter 5.13.4 on JUnit Platform.

Install Git and a local JDK 25, then make the JDK available through `JAVA_HOME` or `PATH`. The first build needs network access to download Gradle and resolve dependencies. The Wrapper pins the Gradle distribution and its SHA-256 checksum. VS Code is optional. The repository recommends the official JetBrains Kotlin extension.

```text
git clone https://github.com/altemily/polytalk-i18n-kotlin.git
cd polytalk-i18n-kotlin
java -version
```

### Windows (PowerShell)

```powershell
.\gradlew.bat run --quiet
.\gradlew.bat test
.\gradlew.bat clean test build --warning-mode all --console=plain
```

### Linux and macOS

```sh
./gradlew run --quiet
./gradlew test
./gradlew clean test build --warning-mode all --console=plain
```

Run the commands individually. Choose `1`, `2`, or `3` when the application prompts for input.

## Example output

An English selection in an interactive terminal:

```text
Select language / Selecione o idioma / Seleccione el idioma
1 - Português
2 - English
3 - Español
Opção: 2

Welcome to PolyTalk!
This is an example of internationalization in Kotlin.
```

Output after selecting Spanish:

```text
¡Bienvenida a PolyTalk!
Este es un ejemplo de internacionalización en Kotlin.
```

## Project layout

```text
.
├── .github/workflows/ci.yml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle/wrapper/
│   ├── gradle-wrapper.jar
│   └── gradle-wrapper.properties
├── gradlew
├── gradlew.bat
└── src/
    ├── main/
    │   ├── kotlin/com/ariane/polytalk/
    │   │   ├── Language.kt
    │   │   ├── Main.kt
    │   │   └── Messages.kt
    │   └── resources/
    │       ├── messages.properties
    │       ├── messages_en_US.properties
    │       ├── messages_es_ES.properties
    │       └── messages_pt_BR.properties
    └── test/kotlin/com/ariane/polytalk/
        ├── CliTest.kt
        ├── LanguageTest.kt
        └── MessagesTest.kt
```

## Design and fallback

- `Main.kt` handles terminal input and output. Its CLI function accepts input and output callbacks so tests can simulate a session.
- `Language.kt` defines the supported language choices and maps input or a locale to a supported language.
- `Messages.kt` loads property bundles with an explicit locale and disables fallback to the JVM's default locale. The application leaves that default unchanged.

For an unsupported locale, the application selects Brazilian Portuguese. If a regional bundle is missing a key, Java can inherit it from the complete root bundle, which supplies Portuguese fallback text and the multilingual menu heading. The menu displays each language name in that language. All bundles declare the same keys, and tests verify each file directly so inherited keys cannot hide missing translations.

## Testing and CI

The test suite covers language selection, blank and invalid input, EOF, whitespace, unsupported locales, bundle loading, key parity, accents, simulated CLI sessions, and independence from the JVM's default locale. Gradle writes HTML reports to `build/reports/tests/test/index.html` and XML results to `build/test-results/test/`.

The GitHub Actions workflow is configured to validate the Wrapper and run a clean test and build on Ubuntu and Windows using Eclipse Temurin JDK 25. It uploads available test reports when a job fails.

## Known limitations and roadmap

PolyTalk runs as an interactive JVM CLI and exits after one language selection. It does not persist language preferences and requires JDK 25. On Windows, accented text may display incorrectly if the terminal or output capture decodes it with a different encoding.

Potential future work:

1. Extract the reusable language selection and message loading into a Kotlin library.
2. Build a separate Android application with Jetpack Compose that reuses the library.
