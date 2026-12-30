package io.github.composefluent.winrt.platform

/**
 * Compile-time platform stub for non-Windows builds.
 *
 * This module deliberately does not emulate COM, WinRT activation, or WinUI.
 * It allows shared application code to identify the selected platform and
 * provides a clear failure if Windows-only functionality is invoked.
 */
public object WinRTPlatform {
    public const val name: String = "linux"
    public const val isSupported: Boolean = false

    /**
     * Fails fast when a caller attempts to use the Windows-only backend.
     */
    public fun ensureAvailable(): Nothing {
        throw UnsupportedOperationException(
            "WinRT and WinUI are Windows-only. Select the Linux UI backend instead."
        )
    }
}
