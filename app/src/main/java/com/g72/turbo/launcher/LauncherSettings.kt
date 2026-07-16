package com.g72.turbo.launcher

data class LauncherSettings(
    val columns: Int = 5,
    val iconScale: Float = 1.0f,
    val animationsEnabled: Boolean = false,
    val lockDesktop: Boolean = false,
    val showGameFolder: Boolean = true,
    val performanceMode: Boolean = true
) {
    companion object {
        fun default() = LauncherSettings()
    }
}
