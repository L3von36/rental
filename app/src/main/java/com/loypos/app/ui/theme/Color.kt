package com.loypos.app.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlin.math.abs

val LoyGreen = Color(0xFF4CAF50)
val LoyGreenPressed = Color(0xFF43A047)
val LoyGreenLight = Color(0xFFE8F5E9)
val LoyGreenDarkText = Color(0xFF1B5E20)
val LoyGreenAccent = Color(0xFF7CB342)
val LoyError = Color(0xFFE53935)
val LoyErrorLight = Color(0xFFFFEBEE)
val LoyErrorTint = Color(0xFFFDE8E8)
val LoyErrorSurface = Color(0xFFFFF3F0)
val LoyWarning = Color(0xFFFF9800)
val LoyWarningLight = Color(0xFFFFF3E0)
val LoyWarningSurface = Color(0xFFFFF8E1)
val LoyWarningDarkText = Color(0xFFB78103)
val LoyInfo = Color(0xFF1976D2)
val LoyInfoLight = Color(0xFFE3F2FD)

val BackOfficeNavy = Color(0xFF162436)
val BackOfficeSlate = Color(0xFF243B55)
val BackOfficeTeal = Color(0xFF0D9488)
val BackOfficeTealLight = Color(0xFFE6FFFA)

val BackOfficeChartEmpty = Color(0xFFE0E0E0)
val BackOfficeNeutralSurface = Color(0xFFF1F5F9)
val BackOfficeNeutralText = Color(0xFF334155)
val BackOfficeHoverSurface = Color(0xFFF8FAFC)

val LoyBackground = Color(0xFFF6F7F8)
val LoySurface = Color(0xFFFFFFFF)
val LoySurfaceVariant = Color(0xFFF1F3F5)
val LoyTileBg = Color(0xFFF1F1F1)
val LoyBorder = Color(0xFFE5E7EB)
val LoyTextPrimary = Color(0xFF1C1B1F)
val LoyTextSecondary = Color(0xFF6B7280)

// Shape lock: one corner-radius scale for the whole app.
// pill 999 | xs 4 | sm 8 | md 10 | lg 12 | xl 16 | 2xl 20
val LoyRadiusXs = 4.dp
val LoyRadiusSm = 8.dp
val LoyRadiusMd = 10.dp
val LoyRadiusLg = 12.dp
val LoyRadiusXl = 16.dp
val LoyRadius2xl = 20.dp
val LoyRadiusPill = 999.dp

val TilePalette = listOf(
    Color(0xFF4CAF50),
    Color(0xFF2196F3),
    Color(0xFFFF9800),
    Color(0xFF9C27B0),
    Color(0xFF009688),
    Color(0xFFE91E63),
    Color(0xFF3F51B5),
    Color(0xFF795548),
    Color(0xFF607D8B),
    Color(0xFFFF5722),
)

fun tileColorFor(key: String): Color {
    if (key.isEmpty()) return TilePalette.first()
    val idx = abs(key.hashCode()) % TilePalette.size
    return TilePalette[idx]
}
