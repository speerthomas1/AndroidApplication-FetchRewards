package com.speerthomas.fetchrewardscodingexercise.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// The two brand colours, sampled from the logo in res/drawable/fetch_rewards.png.
private val FetchPurple = Color(0xFF300C39)
private val FetchGold = Color(0xFFFBA819)

private val LightColors = lightColorScheme(
    primary = FetchPurple,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF3DAFA),
    onPrimaryContainer = FetchPurple,
    secondary = FetchGold,
    onSecondary = Color(0xFF2A1800),
    secondaryContainer = Color(0xFFFFE7BF),
    onSecondaryContainer = FetchPurple,
    // Pure white so the logo, which has an opaque white background, blends in.
    background = Color.White,
    onBackground = Color(0xFF1E1A20),
    surface = Color.White,
    onSurface = Color(0xFF1E1A20),
    surfaceVariant = Color(0xFFEBDFEA),
    onSurfaceVariant = Color(0xFF4B444D),
    outline = Color(0xFF7D747E),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFE8B9F5),
    onPrimary = FetchPurple,
    primaryContainer = Color(0xFF4A2356),
    onPrimaryContainer = Color(0xFFF3DAFA),
    secondary = FetchGold,
    onSecondary = Color(0xFF2A1800),
    secondaryContainer = Color(0xFF5C3F00),
    onSecondaryContainer = Color(0xFFFFE7BF),
    background = Color(0xFF151216),
    onBackground = Color(0xFFE9E0E8),
    surface = Color(0xFF151216),
    onSurface = Color(0xFFE9E0E8),
    surfaceVariant = Color(0xFF4B444D),
    onSurfaceVariant = Color(0xFFCEC3CE),
    outline = Color(0xFF978E98),
)

/** Material 3 theme for the app. Follows the system light/dark setting by default. */
@Composable
fun FetchRewardsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content,
    )
}
