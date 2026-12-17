package com.example.whatsappredesign.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Brand & Accent Greens
val WhatsAppMint = Color(0xFF25D366)
val ElectricEmerald = Color(0xFF39F082)
val ForestEmerald = Color(0xFF128C53)
val ReadBlue = Color(0xFF4CC2FF)
val ReadBlueLight = Color(0xFF0B84C6)

// Avatar Accent Tones
val AvatarTeal = Color(0xFF1C8D81)
val AvatarCoral = Color(0xFFD96559)
val AvatarIndigo = Color(0xFF5A6EE0)
val AvatarAmber = Color(0xFFD9943B)
val AvatarPurple = Color(0xFF985CE0)
val AvatarRose = Color(0xFFD65486)

@Immutable
data class NeoPalette(
    val isDark: Boolean,
    val bgTop: Color,
    val bgBottom: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val border: Color,
    val accent: Color,
    val accentBright: Color,
    val accentSoftBg: Color,
    val onAccent: Color,
    val readTick: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color
)

val DarkNeoPalette = NeoPalette(
    isDark = true,
    bgTop = Color(0xFF0F1B22),
    bgBottom = Color(0xFF0A0F14),
    surface = Color(0xFF131B22),
    surfaceElevated = Color(0xFF1A242E),
    border = Color(0xFF24323F),
    accent = WhatsAppMint,
    accentBright = ElectricEmerald,
    accentSoftBg = Color(0xFF133322),
    onAccent = Color(0xFF0A0F14),
    readTick = ReadBlue,
    textPrimary = Color(0xFFF3F6F9),
    textSecondary = Color(0xFF93A3B3),
    textMuted = Color(0xFF637383)
)

val LightNeoPalette = NeoPalette(
    isDark = false,
    bgTop = Color(0xFFE7F5EE),
    bgBottom = Color(0xFFF4F7F6),
    surface = Color(0xFFFFFFFF),
    surfaceElevated = Color(0xFFFFFFFF),
    border = Color(0xFFDCE6E1),
    accent = ForestEmerald,
    accentBright = ForestEmerald,
    accentSoftBg = Color(0xFFDFF5E8),
    onAccent = Color(0xFFFFFFFF),
    readTick = ReadBlueLight,
    textPrimary = Color(0xFF0E1A14),
    textSecondary = Color(0xFF4C5E55),
    textMuted = Color(0xFF7D8E85)
)

val LocalNeoPalette = staticCompositionLocalOf { DarkNeoPalette }
