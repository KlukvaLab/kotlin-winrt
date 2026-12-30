package io.github.composefluent.winrt.platform

/**
 * Describes the selected Kotlin/WinRT platform implementation.
 *
 * The Windows module is the entry point to the existing WinRT runtime,
 * generated projections, and authoring support.
 */
public object WinRTPlatform {
    public const val name: String = "windows"
    public const val isSupported: Boolean = true

    /**
     * Confirms that the Windows Runtime backend is available.
     */
    public fun ensureAvailable() = Unit
}
