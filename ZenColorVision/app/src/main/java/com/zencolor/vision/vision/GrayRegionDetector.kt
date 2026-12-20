package com.zencolor.vision.vision

import android.graphics.Bitmap

/**
 * لا يعتمد على اللون الرمادي وحده؛ يجب دمج نمط checkerboard
 * وحدود الخلايا واستبعاد الأرقام والخطوط قبل إصدار نقاط النقر.
 */
class GrayRegionDetector {
    fun detect(bitmap: Bitmap, roi: BoardRoi): BoardAnalysis {
        return BoardAnalysis(
            roi = roi,
            targets = emptyList(),
            isReliable = false,
            diagnostic = "لم يتم تفعيل كاشف المناطق بعد؛ لا توجد نقرات آلية."
        )
    }
}
