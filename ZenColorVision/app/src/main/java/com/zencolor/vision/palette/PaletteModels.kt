package com.zencolor.vision.palette

data class PaletteColor(
    val centerX: Float,
    val centerY: Float,
    val colorArgb: Int,
    val selected: Boolean,
    val confidence: Float
)

data class PaletteSnapshot(
    val colors: List<PaletteColor>,
    val canScrollLeft: Boolean,
    val canScrollRight: Boolean,
    val reliable: Boolean
)
