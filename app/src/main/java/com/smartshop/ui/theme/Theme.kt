package com.smartshop.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.filled.Login
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign

// Palette de couleurs rose bébé
val BabyPink = Color(0xFFF8C8DC) // Rose bébé principal
val LightBabyPink = Color(0xFFFCE4EE) // Rose bébé clair
val DarkBabyPink = Color(0xFFD4A4B8) // Rose bébé foncé
val White = Color(0xFFFFFFFF)
val TextColor = Color(0xFF333333)
val SoftGray = Color(0xFFE0E0E0)

// Couleurs pour les états
val ErrorRed = Color(0xFFE53935)
val SuccessGreen = Color(0xFF4CAF50)
val WarningOrange = Color(0xFFFF9800)

// Schéma de couleurs clair (light theme)
private val LightColorScheme = lightColorScheme(
    primary = BabyPink,
    onPrimary = White,
    primaryContainer = BabyPink.copy(alpha = 0.2f),
    onPrimaryContainer = TextColor,

    secondary = DarkBabyPink,
    onSecondary = White,
    secondaryContainer = DarkBabyPink.copy(alpha = 0.2f),
    onSecondaryContainer = TextColor,

    tertiary = LightBabyPink,
    onTertiary = TextColor,
    tertiaryContainer = LightBabyPink,
    onTertiaryContainer = TextColor,

    background = LightBabyPink,
    onBackground = TextColor,

    surface = White,
    onSurface = TextColor,
    surfaceVariant = LightBabyPink,
    onSurfaceVariant = TextColor.copy(alpha = 0.7f),

    error = ErrorRed,
    onError = White,
    errorContainer = ErrorRed.copy(alpha = 0.1f),
    onErrorContainer = ErrorRed,

    outline = SoftGray,
    outlineVariant = SoftGray.copy(alpha = 0.5f)
)

// Schéma de couleurs sombre (dark theme)
private val DarkColorScheme = darkColorScheme(
    primary = BabyPink,
    onPrimary = TextColor,
    primaryContainer = BabyPink.copy(alpha = 0.3f),
    onPrimaryContainer = White,

    secondary = DarkBabyPink,
    onSecondary = TextColor,
    secondaryContainer = DarkBabyPink.copy(alpha = 0.3f),
    onSecondaryContainer = White,

    tertiary = LightBabyPink,
    onTertiary = TextColor,
    tertiaryContainer = LightBabyPink.copy(alpha = 0.3f),
    onTertiaryContainer = White,

    background = Color(0xFF121212), // Noir très foncé
    onBackground = White,

    surface = Color(0xFF1E1E1E), // Noir moins foncé
    onSurface = White,
    surfaceVariant = Color(0xFF2D2D2D),
    onSurfaceVariant = White.copy(alpha = 0.7f),

    error = ErrorRed,
    onError = White,
    errorContainer = ErrorRed.copy(alpha = 0.3f),
    onErrorContainer = ErrorRed.copy(alpha = 0.9f),

    outline = Color(0xFF404040),
    outlineVariant = Color(0xFF505050)
)

@Composable
fun SmartShopTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Désactivé pour utiliser notre thème personnalisé
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // Si dynamicColor est activé et que l'appareil le supporte
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        // Sinon, utiliser notre thème personnalisé
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = if (darkTheme)
                Color(0xFF121212).toArgb()
            else
                BabyPink.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}