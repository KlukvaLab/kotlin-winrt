# Platform modules

The platform modules are the dependency-selection boundary for applications
that share Kotlin code between Windows and Linux.

## Windows

Use `:platforms:windows` on Windows. It provides the platform marker and
re-exports the existing implementation modules:

- `:winrt-runtime`
- `:winrt-projections`
- `:winrt-authoring`

The module currently targets JVM and Kotlin/Native `mingwX64`.

## Linux

Use `:platforms:linux` on Linux. It provides the same
`io.github.composefluent.winrt.platform.WinRTPlatform` API, but the marker
reports that WinRT is unavailable and `ensureAvailable()` fails immediately.
The module targets JVM and Kotlin/Native `linuxX64`.

This is an explicit stub boundary, not a Linux implementation of WinRT or
WinUI. It does not emulate COM, Windows activation, XAML, or Windows App SDK.
The Linux implementation can be filled in later with the appropriate
cross-platform UI backend.

## Selecting a platform

A consumer should select exactly one platform module. Both modules expose the
same fully qualified marker class, so they must not be added to one classpath
at the same time.

The existing runtime, projection, and authoring projects remain at their
current paths for now. The Windows module exposes them as one platform
dependency without changing their internal Gradle paths, generated-source
locations, or existing consumers. This keeps the initial platform split
incremental and leaves the deeper source-set extraction as a separate step.
