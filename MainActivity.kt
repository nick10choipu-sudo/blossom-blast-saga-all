package com.blossomblast.ai

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(28), dp(24), dp(28))
            setBackgroundColor(0xFF090D18.toInt())
        }

        fun label(value: String, size: Float, color: Int): TextView = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            setPadding(0, dp(10), 0, dp(10))
        }

        content.addView(label("BLOSSOM BLAST AI", 26f, 0xFF55F2D0.toInt()))
        content.addView(label("SMART VISION  •  AI SOLVER  •  AUTO TOUCH", 12f, 0xFFB8C7D9.toInt()))

        status = label("Đang kiểm tra trạng thái trợ năng…", 15f, 0xFFFFD166.toInt())
        content.addView(status)

        content.addView(label(
            "HƯỚNG DẪN SỬ DỤNG\n\n" +
                "1. Nhấn nút bên dưới để mở Cài đặt trợ năng.\n" +
                "2. Tìm Blossom Blast AI và bật dịch vụ.\n" +
                "3. Quay lại ứng dụng để kiểm tra trạng thái.\n\n" +
                "Lưu ý: Đây hiện là bản nền tảng. Nhận diện bàn chơi, bộ giải nước đi và tự động chơi chưa được triển khai.",
            15f, 0xFFFFFFFF.toInt()
        ))

        content.addView(Button(this).apply {
            text = "MỞ CÀI ĐẶT TRỢ NĂNG"
            isAllCaps = false
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }, matchWrap())

        content.addView(Button(this).apply {
            text = "KIỂM TRA LẠI TRẠNG THÁI"
            isAllCaps = false
            setOnClickListener { updateServiceStatus() }
        }, matchWrap())

        setContentView(ScrollView(this).apply { addView(content) })
    }

    override fun onResume() {
        super.onResume()
        if (::status.isInitialized) updateServiceStatus()
    }

    private fun updateServiceStatus() {
        val component = ComponentName(this, GameAssistService::class.java)
        val expected = component.flattenToString()
        val enabled = Settings.Secure.getString(
            contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES
        )?.split(':')?.any { it.equals(expected, ignoreCase = true) } == true

        status.text = if (enabled) {
            "TRỢ NĂNG: ĐÃ BẬT ✓\nDịch vụ đã được cấp quyền."
        } else {
            "TRỢ NĂNG: CHƯA BẬT\nHãy bật dịch vụ trong Cài đặt Android."
        }
        status.setTextColor(if (enabled) 0xFF55F2D0.toInt() else 0xFFFFD166.toInt())
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    ).apply { topMargin = dp(8) }
}
