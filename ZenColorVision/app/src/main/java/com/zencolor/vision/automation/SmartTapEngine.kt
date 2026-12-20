package com.zencolor.vision.automation

import com.zencolor.vision.vision.TapTarget

/**
 * يرفض النقاط منخفضة الثقة. لن يبدأ النقر الجماعي قبل تفعيل
 * التحقق البصري بعد كل نقرة أو مجموعة صغيرة من النقرات.
 */
class SmartTapEngine(
    private val minimumConfidence: Float = 0.92f
) {
    fun filterSafeTargets(targets: List<TapTarget>): List<TapTarget> =
        targets.filter { it.confidence >= minimumConfidence }
}
