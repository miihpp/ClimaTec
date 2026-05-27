plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.climatec"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.example.climatec"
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
    implementation(libs.activity.ktx) /** Os implementations q ligam as bibliotecas ao site, como a retrofit, JSON e o google play Location **/
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    implementation("com.squareup.retrofit2:retrofit:3.0.0") /** Conecta a API ao HTML **/
    implementation("com.squareup.retrofit2:converter-gson:3.0.0") /** converte o gson**/
    implementation("com.google.android.gms:play-services-location:21.0.1") /** Dá acesso a localização da pessoa que acessa ao site **/
    testImplementation(libs.junit)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}