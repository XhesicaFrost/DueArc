import java.util.Properties

plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
}

// The signing key lives outside source control. Debug builds require no secrets.
val propertiesFile = rootProject.file(
    providers.environmentVariable("DUEARC_KEY_PROPERTIES").orNull ?: "key.properties"
)
val signing = Properties()
if (propertiesFile.isFile) {
    propertiesFile.inputStream().use { signing.load(it) }
}
val ciKeystore = providers.environmentVariable("DUEARC_KEYSTORE").orNull
val canSign = ciKeystore != null || propertiesFile.isFile

android {
    namespace = "com.xhesica.duearc"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    if (canSign) {
        signingConfigs {
            create("release") {
                if (ciKeystore != null) {
                    storeFile = file(ciKeystore)
                    storePassword = System.getenv("STORE_PASSWORD")
                    keyAlias = System.getenv("KEY_ALIAS")
                    keyPassword = System.getenv("KEY_PASSWORD")
                } else {
                    storeFile = propertiesFile.resolveSibling(signing.getProperty("storeFile"))
                    storePassword = signing.getProperty("storePassword")
                    keyAlias = signing.getProperty("keyAlias")
                    keyPassword = signing.getProperty("keyPassword")
                }
            }
        }
    }

    defaultConfig {
        applicationId = "com.xhesica.duearc"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".preview"
        }
        release {
            if (canSign) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }
}

tasks.matching { it.name == "preReleaseBuild" }.configureEach {
    doFirst {
        check(canSign) { "Set DUEARC_KEY_PROPERTIES or provide android/key.properties to sign DueArc." }
    }
}

flutter {
    source = "../.."
}
