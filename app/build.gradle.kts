plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "com.aethergui.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.aethergui.app"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"

        // Bundled aether core version (kept in app/src/main/jniLibs/<abi>/libaether.so).
        // Update this together with the binary when upgrading the core.
        buildConfigField("String", "AETHER_CORE_VERSION", "\"v2.5.0\"")
        buildConfigField("String", "AETHER_RELEASES_URL", "\"https://github.com/CluvexStudio/Aether/releases\"")
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
        debug {
            isMinifyEnabled = false
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    // The aether core and tun2socks engine are shipped as native libraries.
    packaging {
        jniLibs {
            useLegacyPackaging = false
        }
    }

    sourceSets {
        // Compose resources (fonts) live in the standard location.
        getByName("main").assets.srcDirs("src/main/assets")
    }
}

dependencies {
    // Compose
    implementation("androidx.compose.ui:ui:1.13.1")
    implementation("androidx.compose.ui:ui-graphics:1.13.1")
    implementation("androidx.compose.ui:ui-tooling-preview:1.13.1")
    implementation("androidx.compose.foundation:foundation:1.13.1")
    implementation("androidx.compose.animation:animation:1.13.1")
    implementation("androidx.compose.material3:material3:1.5.0")
    implementation("androidx.compose.material:material-icons-extended:1.7.8")
    debugImplementation("androidx.compose.ui:ui-tooling:1.13.1")

    // Activity / lifecycle / core
    implementation("androidx.core:core-ktx:1.19.1")
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.11.1")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.11.1")
    implementation("androidx.lifecycle:lifecycle-service:2.11.1")
    implementation("androidx.appcompat:appcompat:1.8.0")

    // Per-app biometric lock
    implementation("androidx.biometric:biometric:1.1.0")

    // QR code scanning (CameraX preview + zxing decoding)
    val camerax = "1.6.2"
    implementation("androidx.camera:camera-core:$camerax")
    implementation("androidx.camera:camera-camera2:$camerax")
    implementation("androidx.camera:camera-lifecycle:$camerax")
    implementation("androidx.camera:camera-view:$camerax")
    implementation("com.google.zxing:core:3.5.3")

    // tun2socks engine (hev-socks5-tunnel JNI wrapper) for full-device VPN mode
    implementation("com.zaneschepke:hevtunnel:1.0.1")

    // Persistence
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
}
