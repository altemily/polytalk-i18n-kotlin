import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("jvm") version "2.5.0"
    application
}

kotlin {
    jvmToolchain(25)
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_25)
    }
}

repositories {
    mavenCentral()
}

application {
    mainClass.set("com.ariane.polytalk.MainKt")
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}
