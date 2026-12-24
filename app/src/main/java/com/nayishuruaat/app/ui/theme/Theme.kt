package com.nayishuruaat.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Saffron,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE5D6),
    onPrimaryContainer = Color(0xFF431100),
    secondary = Indigo,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFE7E3FF),
    onSecondaryContainer = Color(0xFF170A63),
    tertiary = Teal,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFC8F6EE),
    onTertiaryContainer = Color(0xFF00201C),
    background = Cream,
    onBackground = Ink,
    surface = Paper,
    onSurface = Ink,
    surfaceVariant = Color(0xFFF6EDE6),
    onSurfaceVariant = InkSoft,
    outline = HairLine,
    outlineVariant = Color(0xFFF2E9E1),
    error = Color(0xFFC0392B),
    onError = Color.White
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFF9B6B),
    onPrimary = Color(0xFF3A1200),
    primaryContainer = Color(0xFF5A2408),
    onPrimaryContainer = Color(0xFFFFDDCB),
    secondary = Color(0xFFC5BCFF),
    onSecondary = Color(0xFF221672),
    secondaryContainer = Color(0xFF362B8C),
    onSecondaryContainer = Color(0xFFE6E1FF),
    tertiary = Color(0xFF6FE0CE),
    onTertiary = Color(0xFF00312B),
    tertiaryContainer = Color(0xFF0A4A42),
    onTertiaryContainer = Color(0xFFC8F6EE),
    background = Night,
    onBackground = NightText,
    surface = NightSurface,
    onSurface = NightText,
    surfaceVariant = NightSurfaceHi,
    onSurfaceVariant = NightTextSoft,
    outline = NightLine,
    outlineVariant = Color(0xFF221F2E),
    error = Color(0xFFFF8A7A),
    onError = Color(0xFF3B0900)
)

@Composable
fun NayiShuruaatTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = NayiTypography,
        content = content
    )
}
