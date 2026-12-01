package io.github.bijooos.chessmaster.core.featureflags

/** Answers whether a feature is switched on. */
interface FeatureFlags {
    fun isEnabled(feature: Feature): Boolean
}

/**
 * Uses each feature's built-in default, with optional overrides by switch key.
 * A remote implementation will supply overrides from the online dashboard.
 */
class LocalFeatureFlags(
    private val overrides: Map<String, Boolean> = emptyMap(),
) : FeatureFlags {
    override fun isEnabled(feature: Feature): Boolean =
        overrides[feature.key] ?: feature.defaultOn
}
