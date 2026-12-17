package com.example.customrpc.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// RVNX's original visual palette: near-black surfaces with a restrained crimson accent.
val DiscordDarkBackground = Color(0xFF08080A)
val DiscordDarkPrimary = Color(0xFFAE1843)
val DiscordDarkSecondary = Color(0xFF191319)
val DiscordDarkText = Color(0xFFF7F2F5)
val DiscordDarkTextMuted = Color(0xFFB1A4B1)
val DiscordGreen = Color(0xFF23A559)
val DiscordYellow = Color(0xFFF0B232)
val DiscordRed = Color(0xFFDA373C)

private val DarkColorScheme = darkColorScheme(
    primary = DiscordDarkPrimary,
    secondary = DiscordDarkSecondary,
    tertiary = DiscordDarkTextMuted,
    background = DiscordDarkBackground,
    surface = DiscordDarkSecondary,
    onPrimary = Color.White,
    onSecondary = DiscordDarkText,
    onTertiary = DiscordDarkText,
    onBackground = DiscordDarkText,
    onSurface = DiscordDarkText,
)

@Composable
fun CustomRPCTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !darkTheme
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}
