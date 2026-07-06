pluginManagement {
    val flutterSdkPath = providers.gradleProperty("flutter.sdk").get()
    includeBuild("$flutterSdkPath/packages/flutter_tools/gradle")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    id("dev.flutter.flutter-plugin-loader") version "1.0.0"
    id("com.android.application").version("8.1.0").apply(false)
    // কোটলিন সংস্করণটি এখানে ২.৩.১০ এ ফিক্স করে দেওয়া হয়েছে
    id("org.jetbrains.kotlin.android").version("2.3.10").apply(false)
}

include(":app")
