package com.zencolor.vision.vision

import android.graphics.Bitmap

/**
 * سيُنفّذ كاشف اللوحة بعد إضافة لقطات اختبار حقيقية.
 * لا نستخدم نسب قص ثابتة لأن موضع اللوحة يتغير بين الأجهزة والواجهات.
 */
class BoardDetector {
    fun detect(bitmap: Bitmap): BoardRoi? {
        // TODO المرحلة الثانية: اكتشاف حدود اللوحة ديناميكياً.
        return null
    }
}
