plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
//    alias(libs.plugins.kotlin.compose)
//    id("kotlin-kapt")
//    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.example.presentation"
    compileSdk = 36

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
}

dependencies {

    // Hilt (Dependency Injection)



//    implementation("androidx.core:core-ktx:1.12.0")
//    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
//    implementation("androidx.activity:activity-compose:1.8.2")
//    implementation("androidx.compose.ui:ui:1.6.1")
//    implementation("androidx.compose.ui:ui-tooling-preview:1.6.1")
//    implementation("androidx.compose.material3:material3:1.2.0")
//    implementation("androidx.compose.material:material-icons-extended:1.6.1")
//// For view models
//    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
//// For navigation
//    implementation("androidx.navigation:navigation-compose:2.7.6")
//// For better datetime handling
//    implementation("org.jetbrains.kotlinx:kotlinx-datetime:0.4.1")
//    implementation("com.google.dagger:hilt-android:2.57.1")
//    kapt("com.google.dagger:hilt-compiler:2.57.1")
//
//    // Navigation
//    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")
//    implementation("androidx.navigation:navigation-compose:2.8.3")
//
//    // Image Loading (Coil is better for Compose)
//    implementation("io.coil-kt:coil-compose:2.6.0")
//    implementation(libs.androidx.material3)
//    androidTestImplementation(platform(libs.androidx.compose.bom))
//    implementation(libs.androidx.activity.compose)
//    implementation(platform(libs.androidx.compose.bom))
//    implementation(libs.androidx.lifecycle.runtime.ktx)
//    debugImplementation(libs.androidx.ui.tooling)

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}