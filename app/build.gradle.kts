plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.pr911pop2homyakovpr23102"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.pr911pop2homyakovpr23102"
        minSdk = 21
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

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

    implementation(libs.androidx.appcompat)
    implementation(libs.play.services.maps)
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8:2.2.0")
}