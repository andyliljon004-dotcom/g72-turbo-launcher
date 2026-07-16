package com.g72.turbo.launcher

import org.junit.Assert.assertEquals
import org.junit.Test

class LauncherUiLogicTest {
    @Test
    fun filterAppsByQueryIsCaseInsensitive() {
        val apps = listOf(
            LauncherApp("Fortnite", true),
            LauncherApp("Spotify", false),
            LauncherApp("Chrome", false)
        )

        val filtered = filterApps(apps, "f")

        assertEquals(listOf("Fortnite"), filtered.map { it.name })
    }
}
