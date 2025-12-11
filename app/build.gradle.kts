plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.androidapp3v2"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.androidapp3v2"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }



    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    // AndroidX Core
    implementation("androidx.core:core-ktx:1.12.0")

    // AppCompat (needed for AppCompatActivity)
    implementation("androidx.appcompat:appcompat:1.6.1")

    // Material components
    implementation("com.google.android.material:material:1.11.0")

    // Activity / registerForActivityResult
    implementation("androidx.activity:activity-ktx:1.9.0")

    // Play Services for GPS
    implementation("com.google.android.gms:play-services-location:21.1.0")

    // ConstraintLayout (optional)
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
}
