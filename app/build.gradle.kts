plugins {

    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android) // <--- Verifica que diga punto android
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.google.gms.google.services)

}

android {
    namespace = "com.example.ejercicio2"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.ejercicio2"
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
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.firebase.crashlytics)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    dependencies {
        // Jetpack Compose & Navigation
        implementation("androidx.navigation:navigation-compose:2.7.7")

        // DataStore Preferences
        implementation("androidx.datastore:datastore-preferences:1.0.0")

        // Firebase Authentication
        implementation(platform("com.google.firebase:firebase-bom:32.8.0"))
        implementation("com.google.firebase:firebase-auth-ktx")

        // Lifecycle & ViewModel
        implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

        implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

        dependencies {


            // Firebase Authentication
            implementation(platform("com.google.firebase:firebase-bom:33.1.0"))
            implementation("com.google.firebase:firebase-auth-ktx")

            // DataStore (para la persistencia manual)
            implementation("androidx.datastore:datastore-preferences:1.1.1")

            // Navigation (para moverte entre pantallas)
            implementation("androidx.navigation:navigation-compose:2.7.7")
        }
    }


}