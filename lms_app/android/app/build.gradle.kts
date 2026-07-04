plugins {
    id("com.android.application")
    id("dev.flutter.flutter-gradle-plugin")
    // Plugin Firebase ditambahkan di sini
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.lms_app"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    defaultConfig {
        applicationId = "com.example.lms_app"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }
}

flutter {
    source = "../.."
}

dependencies {
    // Import the BoM for the Firebase platform
    implementation(platform("com.google.firebase:firebase-bom:33.1.0"))
    
    // Declare the dependency for the Analytics library
    // Ketika menggunakan BoM, kamu tidak perlu menuliskan versi library Firebase di sini
    implementation("com.google.firebase:firebase-analytics")
}