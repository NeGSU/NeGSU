package com.negsu.app.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb

// NeGSU identity: graphite ink with a warm honey accent, taken from the pencil-sketch bear icon.
val NeGSUInk = Color(0xFF22252B)
val NeGSUHoney = Color(0xFFE8A33D)
val NeGSUPaper = Color(0xFFFBF8F3)

// Used instead of the system's dynamic color (Android 12+) on older releases.
val FallbackSeedColor = NeGSUHoney

val keyColorOptions = listOf(
    NeGSUHoney.toArgb(),
    Color(0xFFE5654B).toArgb(),
    Color(0xFFD64F8B).toArgb(),
    Color(0xFF8E6BD8).toArgb(),
    Color(0xFF4F6BED).toArgb(),
    Color(0xFF2A9DF4).toArgb(),
    Color(0xFF1FB5A8).toArgb(),
    Color(0xFF3FAE6A).toArgb(),
    Color(0xFF9BB534).toArgb(),
    Color(0xFF8A6E5A).toArgb(),
    Color(0xFF607D8F).toArgb(),
    NeGSUInk.toArgb(),
)
