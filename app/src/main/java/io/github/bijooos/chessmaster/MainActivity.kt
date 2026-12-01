package io.github.bijooos.chessmaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import io.github.bijooos.chessmaster.core.featureflags.LocalFeatureFlags
import io.github.bijooos.chessmaster.ui.HomeScreen
import io.github.bijooos.chessmaster.ui.theme.ChessMasterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Local defaults for now. A remote source (Firebase Remote Config)
        // plugs in here later so features can be switched without an update.
        val flags = LocalFeatureFlags()
        setContent {
            ChessMasterTheme {
                HomeScreen(flags = flags)
            }
        }
    }
}
