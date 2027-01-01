@file:Suppress("UnstableApiUsage")

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.bzlzhh.plugin.ngg"
    compileSdk = 34

    buildFeatures {
        buildConfig = true
    }
    ndkVersion = "27.3.13750724"
externalNativeBuild {
    cmake {
        path = file("src/main/cpp/CMakeLists.txt")
    }
}
    defaultConfig {
        applicationId = "com.bzlzhh.plugin.ngg"
        minSdk = 26
        targetSdk = 34
        versionCode = 46
        versionName = "Release 0.4.6-mc26.4"
        ndk {
    abiFilters += "arm64-v8a"
        }
        manifestPlaceholders["des"] = "Krypton Wrapper (OpenGL 3.3+)"
        manifestPlaceholders["renderer"] = "NGGL4ES:libng_gl4es.so:libng_egl.so"
        manifestPlaceholders["boatEnv"] = mutableMapOf<String, String>().apply {
            put("LIBGL_USE_MC_COLOR", "1")
            put("LIBGL_GL", "33")
            put("LIBGL_ES", "3")
            put("LIBGL_NOERROR", "1")
            put("LIBGL_SRGB", "0")
            put("LIBGL_BATCH", "1")
            put("LIBGL_VAO", "1")
            put("LIBGL_SILENTSTUB", "1")
            put("LIBGL_SKIPTEXCOPIES", "1")
            put("LIBGL_AUTOMIPMAP", "0")
        }.run {
            var env = ""
            forEach { (key, value) ->
                env += "$key=$value:"
            }
            env.dropLast(1)
        }
        manifestPlaceholders["pojavEnv"] =
            manifestPlaceholders["boatEnv"] as String +
                    (mutableMapOf<String, String>().apply {
                        put("POJAV_RENDERER", "opengles3")
                    }.run {
                        var env = ":"
                        forEach { (key, value) ->
                            env += "$key=$value:"
                        }
                        env.dropLast(1)
                    })

        buildConfigField("boolean", "useANGLE", "false")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
        configureEach {
            resValue("string", "app_name", "Krypton Wrapper")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("com.google.android.material:material:1.11.0")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("io.noties.markwon:core:4.6.2")
    implementation("io.noties.markwon:ext-strikethrough:4.6.2")
    implementation(project(":NGG"))
}
