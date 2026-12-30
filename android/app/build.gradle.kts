plugins {
    id("com.android.application")
}

android {
    namespace = "com.s380relay.client"
    compileSdk = 37            // core-ktx 1.20 requires 37+; targetSdk stays 34

    defaultConfig {
        applicationId = "com.s380relay.client"
        minSdk = 24            // core-ktx 1.20 requires 24+ (HCE prefix AIDs need 21+)
        targetSdk = 34
        versionCode = 1
        versionName = "0.1"
    }

    signingConfigs {
        // CI points this at a fixed keystore (see .github/workflows/android.yml)
        // so every build has the same signature; locally the default
        // ~/.android/debug.keystore is used.
        getByName("debug") {
            System.getenv("DEBUG_KEYSTORE")?.let { storeFile = file(it) }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    // Kotlin's jvmTarget follows compileOptions.targetCompatibility.
}

dependencies {
    implementation("androidx.core:core-ktx:1.20.0")
    implementation("androidx.appcompat:appcompat:1.7.0")
}
