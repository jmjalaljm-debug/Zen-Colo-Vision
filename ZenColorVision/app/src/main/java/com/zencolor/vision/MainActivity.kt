package com.zencolor.vision

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.zencolor.vision.automation.ZenAccessibilityService

class MainActivity : Activity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        buildScreen()
    }

    override fun onResume() {
        super.onResume()
        refreshStatus()
    }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 36, 28, 28)
            setBackgroundColor(0xFFF4F5FA.toInt())
        }

        val title = TextView(this).apply {
            text = "Zen Color Vision"
            textSize = 27f
            setTextColor(0xFF1A237E.toInt())
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "مساعد تحليل لوحة Zen Color"
            textSize = 16f
            setTextColor(0xFF444444.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 26)
        }

        statusText = TextView(this).apply {
            textSize = 15f
            setTextColor(0xFF222222.toInt())
            gravity = Gravity.CENTER
            setPadding(12, 18, 12, 18)
        }

        val accessibilityButton = Button(this).apply {
            text = "تفعيل خدمة النقر"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        val startButton = Button(this).apply {
            text = "Start"
            isAllCaps = false
            setOnClickListener {
                if (!ZenAccessibilityService.isEnabled) {
                    Toast.makeText(
                        this@MainActivity,
                        "فعّل خدمة النقر أولاً من إعدادات إمكانية الوصول",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    ZenAccessibilityService.requestStart()
                    statusText.text = "تم تشغيل وضع الاستعداد.\nتحليل اللوحة لم يُفعّل بعد."
                }
            }
        }

        val stopButton = Button(this).apply {
            text = "إيقاف"
            isAllCaps = false
            setOnClickListener {
                ZenAccessibilityService.requestStop()
                statusText.text = "تم إيقاف الأتمتة."
            }
        }

        val note = TextView(this).apply {
            text = "النسخة الحالية هي أساس قابل للبناء. لا تنفّذ نقرات تلقائية بعد؛ سنضيف التقاط الشاشة وكشف المناطق والتحقق قبل تفعيل النقر."
            textSize = 14f
            setTextColor(0xFF555555.toInt())
            setPadding(4, 28, 4, 0)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(statusText)
        root.addView(accessibilityButton)
        root.addView(startButton)
        root.addView(stopButton)
        root.addView(note)
        setContentView(root)
        refreshStatus()
    }

    private fun refreshStatus() {
        if (!::statusText.isInitialized) return
        statusText.text = if (ZenAccessibilityService.isEnabled) {
            "خدمة النقر: مفعّلة\nالحالة: جاهز للمرحلة التالية"
        } else {
            "خدمة النقر: غير مفعّلة\nفعّلها من الزر أدناه"
        }
    }
}
