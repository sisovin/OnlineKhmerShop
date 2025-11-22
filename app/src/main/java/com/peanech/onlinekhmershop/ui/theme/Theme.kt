package com.peanech.onlinekhmershop.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF4CAF50), // Primary Green
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE8F5E8),
    onPrimaryContainer = Color(0xFF4CAF50),
    secondary = Color(0xFFFF9800), // Accent Orange
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFF3E0),
    onSecondaryContainer = Color(0xFFFF9800),
    tertiary = Color(0xFFFFC107), // Rating Yellow
    onTertiary = Color.Black,
    background = Color(0xFFFFFFFF), // Background White
    onBackground = Color(0xFF212121), // Text Dark Gray
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF212121),
    surfaceVariant = Color(0xFFBDBDBD), // Divider Gray
    onSurfaceVariant = Color(0xFF757575), // Text Light Gray
    error = Color(0xFFD32F2F),
    onError = Color.White,
    outline = Color(0xFFBDBDBD)
)

@Composable
fun OnlineKhmerShopTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}