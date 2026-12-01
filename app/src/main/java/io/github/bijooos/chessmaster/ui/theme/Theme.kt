package io.github.bijooos.chessmaster.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Green = Color(0xFF2E7D5B)
private val Sand = Color(0xFFE9D8B4)

private val LightColors = lightColorScheme(primary = Green, secondary = Sand)
private val DarkColors = darkColorScheme(primary = Color(0xFF7BC8A4), secondary = Sand)

@Composable
fun ChessMasterTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content,
    )
}
