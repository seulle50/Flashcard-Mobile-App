package com.example.flashcardsapplication.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = FlashPrimary,
    onPrimary = FlashOnPrimary,
    primaryContainer = FlashPrimaryContainer,
    onPrimaryContainer = FlashOnPrimaryContainer,
    secondary = FlashSecondary,
    onSecondary = FlashOnSecondary,
    secondaryContainer = FlashSecondaryContainer,
    onSecondaryContainer = FlashOnSecondaryContainer,
    background = FlashOnSurface,
    surface = FlashOnSurface,
    error = FlashError,
    onError = FlashOnError,
    errorContainer = FlashErrorContainer,
    onErrorContainer = FlashOnErrorContainer
)

private val LightColorScheme = lightColorScheme(
    primary = FlashPrimary,
    onPrimary = FlashOnPrimary,
    primaryContainer = FlashPrimaryContainer,
    onPrimaryContainer = FlashOnPrimaryContainer,
    secondary = FlashSecondary,
    onSecondary = FlashOnSecondary,
    secondaryContainer = FlashSecondaryContainer,
    onSecondaryContainer = FlashOnSecondaryContainer,
    tertiary = FlashTertiary,
    onTertiary = FlashOnTertiary,
    tertiaryContainer = FlashTertiaryContainer,
    onTertiaryContainer = FlashOnTertiaryContainer,
    background = FlashBackground,
    surface = FlashSurface,
    onBackground = FlashOnBackground,
    onSurface = FlashOnSurface,
    surfaceVariant = FlashSurfaceVariant,
    onSurfaceVariant = FlashOnSurfaceVariant,
    error = FlashError,
    onError = FlashOnError,
    errorContainer = FlashErrorContainer,
    onErrorContainer = FlashOnErrorContainer
)

@Composable
fun FlashcardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
