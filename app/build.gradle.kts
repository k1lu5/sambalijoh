plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose) // biarkan kalau katalogmu sudah mengatur compose compiler
}

android {
    namespace = "com.example.sambalijo"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.sambalijo"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }

    buildFeatures {
        compose = true
    }

    // Jika katalog plugin TIDAK otomatis set compiler extension, tambah ini:
    // composeOptions {
    //     kotlinCompilerExtensionVersion = "1.6.11"
    // }
}

dependencies {
    // --- Compose BOM: satu baris mengunci semua versi Compose ---
    implementation(platform(libs.androidx.compose.bom))

    // Core Compose (tanpa versi eksplisit, dipasok oleh BOM)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)

    // Material3 (pilih ini, jangan campur material2)
    implementation(libs.androidx.material3)

    // Activity & Lifecycle (pakai versi dari version catalog-mu)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // AndroidX Core KTX
    implementation(libs.androidx.core.ktx)

    // Testing & tooling
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}
