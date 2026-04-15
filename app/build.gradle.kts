plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.app.campusevent.v1"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.app.campusevent.v1"
        minSdk = 24
        targetSdk = 36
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
}

dependencies {
    // Library AndroidX Core KTX untuk fitur Kotlin
    implementation("androidx.core:core-ktx:1.13.1")
    // Library AppCompat untuk kompatibilitas UI
    implementation("androidx.appcompat:appcompat:1.7.0")
    // Material Design Components
    implementation("com.google.android.material:material:1.12.0")
    // ConstraintLayout untuk layout fleksibel
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    // SplashScreen API untuk layar pembuka
    implementation("androidx.core:core-splashscreen:1.0.1")

    // Dependensi yang diambil dari katalog libs (versi dikelola di gradle/libs.versions.toml)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // Dependensi untuk unit testing
    testImplementation(libs.junit)
    // Dependensi untuk instrumented testing (JUnit dan Espresso)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}