plugins {
    alias(libs.plugins.kotlinMultiplatform)
}

description = "Linux compile-time stubs for applications that also target Kotlin/WinRT."

kotlin {
    jvm()
    linuxX64()
}
