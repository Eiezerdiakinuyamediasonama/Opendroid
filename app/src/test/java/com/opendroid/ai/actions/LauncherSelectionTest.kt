package com.opendroid.ai.actions

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LauncherSelectionTest {
    private val notes = LauncherCandidate("Samsung Notes", "com.samsung.android.app.notes")
    private val addon = LauncherCandidate("Samsung Notes Add-ons", "com.samsung.android.app.notes.addons")

    @Test fun samsungNotesPrefersActualApp() {
        assertEquals(notes.packageName, selectLauncherPackage("Samsung Notes", listOf(addon, notes)))
    }

    @Test fun samsungNotesDoesNotSelectAddonWhenMissing() {
        assertNull(selectLauncherPackage("Samsung Notes", listOf(addon)))
    }

    @Test fun ambiguousLabelsAreNotGuessed() {
        assertNull(selectLauncherPackage("Notes", listOf(notes, addon)))
    }

    @Test fun exactPackageAndExactLabelWork() {
        assertEquals(notes.packageName, selectLauncherPackage(notes.packageName, listOf(addon, notes)))
        assertEquals("example.clock", selectLauncherPackage("Clock", listOf(LauncherCandidate("Clock Extra", "example.extra"), LauncherCandidate("Clock", "example.clock"))))
    }
}
