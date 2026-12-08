plugins {
    id("com.android.application")
}

android {
    namespace = "dev.brain.sandbox"
    compileSdk = 36

    defaultConfig {
        applicationId = "dev.brain.sandbox"
        minSdk = 28
        targetSdk = 36
        versionCode = 1
        versionName = "0.1"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
}
