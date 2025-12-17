package com.smartshop.ui.theme

import androidx.compose.ui.graphics.Color

// Palette de couleurs rose bébé - version consolidée
object SmartShopColors {
    // Couleurs principales
    val BabyPink = Color(0xFFF8C8DC) // Rose bébé principal
    val LightBabyPink = Color(0xFFFCE4EE) // Rose bébé clair (arrière-plan)
    val DarkBabyPink = Color(0xFFD4A4B8) // Rose bébé foncé

    // Couleurs neutres
    val White = Color(0xFFFFFFFF)
    val Black = Color(0xFF000000)
    val TextColor = Color(0xFF333333) // Gris foncé pour le texte
    val SecondaryTextColor = Color(0xFF666666) // Gris moyen
    val HintTextColor = Color(0xFF999999) // Gris clair
    val SoftGray = Color(0xFFE0E0E0) // Bordure/diviseur

    // Couleurs sémantiques
    val Error = Color(0xFFE53935) // Rouge pour erreurs
    val Success = Color(0xFF4CAF50) // Vert pour succès
    val Warning = Color(0xFFFF9800) // Orange pour avertissements
    val Info = Color(0xFF2196F3) // Bleu pour informations

    // Couleurs pour états
    val Disabled = Color(0xFFBDBDBD)
    val Selected = Color(0xFFE3F2FD)

    // Couleurs spécifiques aux composants
    val CardBackground = White
    val DialogBackground = White
    val BottomNavBackground = White
    val SearchBarBackground = White

    // Couleurs pour dark mode
    val DarkBackground = Color(0xFF121212)
    val DarkSurface = Color(0xFF1E1E1E)
    val DarkText = Color(0xFFFFFFFF)
    val DarkSecondaryText = Color(0xFFB3B3B3)
}
