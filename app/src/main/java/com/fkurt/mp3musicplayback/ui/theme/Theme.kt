package com.fkurt.mp3musicplayback.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

// Renkler
val AppPurple200 = Color(0xFFBB86FC)
val AppPurple500 = Color(0xFF6200EE)
val AppPurple700 = Color(0xFF3700B3)
val AppTeal200 = Color(0xFF03DAC5)

// ColorScheme
private val DarkColorScheme = darkColorScheme(
    primary = AppPurple200,
    secondary = AppTeal200,
    tertiary = AppPurple700
)

private val LightColorScheme = lightColorScheme(
    primary = AppPurple500,
    secondary = AppTeal200,
    tertiary = AppPurple700
)

// Shapes
private val AppShapes = Shapes(
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(4.dp),
    large = RoundedCornerShape(0.dp)
)

// Typography
private val AppTypography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    )
    // Diğer stilleri de ekleyebilirsin
)

// Tema Composable
@Composable
fun Mp3MusicPlayBackTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
