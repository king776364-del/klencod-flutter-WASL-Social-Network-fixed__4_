pluginManagement {
    val flutterSdkPath =
        run {
            val properties = java.util.Properties()
            file("local.properties").inputStream().use { properties.load(it) }
            val flutterSdkPath = properties.getProperty("flutter.sdk")
            require(flutterSdkPath != null) { "flutter.sdk not set in local.properties" }
            flutterSdkPath
        }

    includeBuild("$flutterSdkPath/packages/flutter_tools/gradle")

    repositories {
        // Google's official Maven Central mirror first: shared CI runners often
        // receive "429 Too Many Requests" from repo.maven.apache.org itself.
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("dev.flutter.flutter-plugin-loader") version "1.0.0"
    // AGP 8.9.3 + Gradle 8.14 + JDK 17: the widest-compatibility toolchain.
    // AGP 8.9.3 needs Gradle >= 8.11.1, so it builds on CI images that ship
    // Gradle 8.14 and JDK 17 (Klencod / GitHub runners) as well as locally.
    id("com.android.application") version "8.9.3" apply false
    id("org.jetbrains.kotlin.android") version "2.1.20" apply false
}

include(":app")
