package com.ryoobach.onvifmanager

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(20))
            setBackgroundColor(Color.rgb(245,247,250))
        }
        fun text(value: String, size: Float, bold: Boolean = false): TextView =
            TextView(this).apply { text = value; textSize = size; setTextColor(Color.rgb(30,41,59)); if (bold) setTypeface(null, 1) }
        root.addView(text("ONVIF Manager", 25f, true))
        root.addView(text("카메라 초기 설정 및 녹화기 연결", 14f).apply { setPadding(0, dp(5), 0, dp(20)) })
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(16))
            setBackgroundColor(Color.WHITE)
        }
        card.addView(text("카메라 연결", 19f, true))
        card.addView(text("USB-C 유선 LAN 또는 공유기 네트워크", 13f).apply { setPadding(0, dp(8), 0, dp(12)) })
        val search = Button(this).apply { text = "카메라 검색" }
        card.addView(search)
        card.addView(text("검색된 카메라", 17f, true).apply { setPadding(0, dp(18), 0, dp(8)) })
        card.addView(text("아직 검색된 카메라가 없습니다.\n카메라를 연결한 뒤 검색을 눌러주세요.", 14f))
        card.addView(text("네트워크 설정", 17f, true).apply { setPadding(0, dp(20), 0, dp(8)) })
        val ip = EditText(this).apply { hint = "새 IP 주소 (예: 192.168.1.101)" }
        card.addView(ip)
        val mask = EditText(this).apply { hint = "서브넷 마스크 (예: 255.255.255.0)" }
        card.addView(mask)
        val gateway = EditText(this).apply { hint = "게이트웨이 (예: 192.168.1.1)" }
        card.addView(gateway)
        card.addView(Button(this).apply { text = "IP 주소 변경 및 저장"; isEnabled = false })
        root.addView(card)
        root.addView(text("Ryoo Jaesang & ChoiPD", 13f, true).apply { gravity = Gravity.CENTER; setPadding(0, dp(20), 0, 0) })
        search.setOnClickListener { Toast.makeText(this, "카메라 검색 기능은 다음 개발 단계에서 연결됩니다.", Toast.LENGTH_LONG).show() }
        setContentView(ScrollView(this).apply { addView(root) })
    }
}
