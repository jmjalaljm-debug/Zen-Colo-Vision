package com.zencolor.vision.vision

data class BoardRoi(
    val left: Int,
    val top: Int,
    val right: Int,
    val bottom: Int
) {
    val width: Int get() = (right - left).coerceAtLeast(0)
    val height: Int get() = (bottom - top).coerceAtLeast(0)
}

data class TapTarget(
    val x: Float,
    val y: Float,
    val confidence: Float,
    val componentArea: Int
)

data class BoardAnalysis(
    val roi: BoardRoi?,
    val targets: List<TapTarget>,
    val isReliable: Boolean,
    val diagnostic: String
)
