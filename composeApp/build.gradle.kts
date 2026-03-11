import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }
    
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.runtime.compose)

            implementation(libs.koin.core)
            implementation(libs.koin.compose)
            implementation(libs.koin.compose.viewmodel)

            // implementation("io.kotzilla:kotzilla-sdk:1.2.0-Beta3")
            implementation("io.kotzilla:kotzilla-sdk-ktor3:1.3.1")

//            implementation(project(":feature:auth"))
//            implementation(project(":feature:details"))
//            implementation(project(":feature:home"))
//            implementation(project(":feature:profile"))
//            implementation(project(":feature:admin_panel"))
//            implementation(project(":feature:admin_panel:manage_product"))
//            implementation(project(":feature:home:products_overview"))
//            implementation(project(":feature:home:cart"))
//            implementation(project(":feature:home:cart:checkout"))
//            implementation(project(":feature:home:categories:category_search"))
//            implementation(project(":feature:payment_completed"))
//            implementation(project(":data"))
//            implementation(project(":shared"))
        }
    }
}

android {
    namespace = "br.com.diveup.nutrisport"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "br.com.diveup.nutrisport"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

