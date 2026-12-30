plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

description = "Windows platform entry point for Kotlin/WinRT."

kotlin {
    jvm()
    mingwX64()

    sourceSets {
        commonMain.dependencies {
            // Keep the existing implementation modules intact while exposing them
            // through a single platform-specific dependency.
            api(projects.winrtRuntime)
            api(projects.winrtProjections)
            api(projects.winrtAuthoring)
        }
    }
}
