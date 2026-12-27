buildscript {
    val kotlinVersion by extra("2.4.0")
    repositories {
        // Google's Maven Central mirror, as Maven Central rate-limits shared CI runners
        if (System.getenv("CI") == "true") maven(url = "https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
        maven { url = uri("https://www.jitpack.io") }
        gradlePluginPortal()
        google()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:9.5.3")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:$kotlinVersion")
    }
}

plugins {
    id("com.vanniktech.maven.publish") version "0.32.0"
}

allprojects {
    repositories {
        // Google's Maven Central mirror, as Maven Central rate-limits shared CI runners
        if (System.getenv("CI") == "true") maven(url = "https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
        maven { url = uri("https://www.jitpack.io") }
        gradlePluginPortal()
        google()
    }
}
