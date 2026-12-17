package com.example.customrpc.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// RVNX visual system: graphite surfaces, muted crimson accents and high-contrast text.
val DiscordDarkBackground = Color(0xFF09090C)
val DiscordDarkPrimary = Color(0xFFE23B64)
val DiscordDarkSecondary = Color(0xFF17171D)
val DiscordDarkText = Color(0xFFF5F3F5)
val DiscordDarkTextMuted = Color(0xFF9C9AA5)
val DiscordGreen = Color(0xFF38D996)
val DiscordYellow = Color(0xFFFFC46B)
val DiscordRed = Color(0xFFFF5470)
val RvnxSurface = Color(0xFF202027)
val RvnxStroke = Color(0xFF303039)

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
            window.statusBarColor = DiscordDarkBackground.hashCode().let { android.graphics.Color.rgb(9, 9, 12) }
            window.navigationBarColor = android.graphics.Color.rgb(9, 9, 12)
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
        }
    }
    MaterialTheme(colorScheme = DarkColorScheme, content = content)
}
