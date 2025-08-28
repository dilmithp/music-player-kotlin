plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
}

android {
    namespace = "com.harshRajpurohit.musicPlayer"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.harshRajpurohit.musicPlayer"
        minSdk = 21
        targetSdk = 34
        versionCode = 11
        versionName = "2.0.1"

        buildConfigField("String", "VERSION_NAME", "\"$versionName\"")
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.legacy.support)
    implementation(libs.glide)
    implementation(libs.gson)
    implementation(libs.androidx.media)
    implementation("com.github.lukelorusso:VerticalSeekBar:1.2.7")



    // Use a different vertical seekbar library
    implementation("com.h6ah4i.android.widget.verticalseekbar:verticalseekbar:1.0.0")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}
