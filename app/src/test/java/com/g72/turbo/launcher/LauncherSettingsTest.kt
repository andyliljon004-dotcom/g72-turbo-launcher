package com.g72.turbo.launcher

import org.junit.Assert.assertEquals
import org.junit.Test

class LauncherSettingsTest {
    @Test
    fun defaultSettingsUseBalancedValues() {
        val settings = LauncherSettings.default()

        assertEquals(5, settings.columns)
        assertEquals(1.0f, settings.iconScale)
        assertEquals(false, settings.animationsEnabled)
        assertEquals(false, settings.lockDesktop)
    }

    @Test
    fun settingsCanBeCopiedWithOverrides() {
        val base = LauncherSettings.default()
        val updated = base.copy(columns = 6, iconScale = 1.1f, animationsEnabled = true)

        assertEquals(6, updated.columns)
        assertEquals(1.1f, updated.iconScale)
        assertEquals(true, updated.animationsEnabled)
    }
}
