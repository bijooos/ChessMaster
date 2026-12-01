package io.github.bijooos.chessmaster.core.featureflags

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalFeatureFlagsTest {
    @Test
    fun usesDefaultsWhenNoOverride() {
        val flags = LocalFeatureFlags()
        Feature.entries.forEach { assertEquals(it.defaultOn, flags.isEnabled(it)) }
    }

    @Test
    fun overrideSwitchesFeatureOff() {
        val flags = LocalFeatureFlags(mapOf("puzzles" to false))
        assertFalse(flags.isEnabled(Feature.PUZZLES))
        assertTrue(flags.isEnabled(Feature.PLAY_AI))
    }

    @Test
    fun switchKeysAreUnique() {
        val keys = Feature.entries.map { it.key }
        assertEquals(keys.size, keys.toSet().size)
    }
}
