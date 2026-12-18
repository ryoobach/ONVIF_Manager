package com.ryoobach.onvifmanager

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
    private val ink = Color.rgb(30, 41, 59)
    private val muted = Color.rgb(100, 116, 139)
    private val blue = Color.rgb(37, 99, 235)

    private fun label(value: String, size: Float = 14f, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(ink)
            if (bold) setTypeface(null, Typeface.BOLD)
        }

    private fun field(hintText: String, value: String = ""): EditText =
        EditText(this).apply {
            hint = hintText
            setText(value)
            textSize = 14f
            singleLine = true
            setPadding(dp(12), dp(8), dp(12), dp(8))
            background = getDrawable(android.R.drawable.edit_text)
        }

    private fun addField(parent: LinearLayout, title: String, hint: String, value: String = ""): EditText {
        parent.addView(label(title, 12f, true).apply {
            setTextColor(muted)
            setPadding(dp(2), dp(7), 0, dp(2))
        })
        val edit = field(hint, value)
        parent.addView(edit, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, dp(46)
        ).apply { bottomMargin = dp(2) })
        return edit
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(18), dp(16), dp(16))
            setBackgroundColor(Color.rgb(245, 247, 250))
        }

        root.addView(label("ONVIF Manager", 24f, true).apply {
            setPadding(0, 0, 0, dp(12))
        })

        val topRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        topRow.addView(label("카메라 초기 설정 및 녹화기 연결", 13f, true),
            LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f))
        val search = Button(this).apply {
            text = "⌕  카메라 검색"
            textSize = 12f
            isAllCaps = false
            setTextColor(Color.WHITE)
            backgroundTintList = android.content.res.ColorStateList.valueOf(blue)
            minHeight = dp(42)
            setPadding(dp(8), 0, dp(8), 0)
        }
        topRow.addView(search)
        root.addView(topRow)

        val cameraPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(14), dp(14), dp(14))
            setBackgroundColor(Color.WHITE)
        }
        cameraPanel.addView(label("검색된 카메라가 없습니다.", 15f, true))
        cameraPanel.addView(label("설정을 확인해 주세요...", 13f).apply {
            setTextColor(muted)
            setPadding(0, dp(5), 0, 0)
        })
        root.addView(cameraPanel, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, dp(104)
        ).apply { topMargin = dp(12) })

        root.addView(label("카메라 네트워크 설정", 18f, true).apply {
            setPadding(0, dp(18), 0, dp(5))
        })

        val settings = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(8), dp(14), dp(12))
            setBackgroundColor(Color.WHITE)
        }
        addField(settings, "IP 주소", "예: 192.168.0.21", "192.168.0.21")
        addField(settings, "서브넷 마스크", "예: 255.255.255.0", "255.255.255.0")
        addField(settings, "게이트웨이", "예: 192.168.0.1", "192.168.0.1")
        addField(settings, "기본 DNS", "예: 192.168.0.1", "192.168.0.1")
        addField(settings, "보조 DNS", "선택 입력")
        addField(settings, "HTTP 포트", "예: 80", "80")
        addField(settings, "RTSP 포트", "예: 554", "554")
        addField(settings, "ONVIF 포트", "카메라에서 확인")
        addField(settings, "사용자 이름", "카메라 사용자 이름", "admin")
        addField(settings, "비밀번호", "카메라 비밀번호", "123456")

        val save = Button(this).apply {
            text = "설정 저장"
            isAllCaps = false
            setTextColor(Color.WHITE)
            backgroundTintList = android.content.res.ColorStateList.valueOf(blue)
        }
        settings.addView(save, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, dp(48)
        ).apply { topMargin = dp(12) })
        root.addView(settings)

        val footer = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, dp(18), 0, dp(8))
        }
        val logo = ImageView(this).apply {
            try {
                setImageResource(R.drawable.js_choipd_icon)
                scaleType = ImageView.ScaleType.FIT_CENTER
            } catch (_: Exception) { visibility = ImageView.GONE }
        }
        footer.addView(logo, LinearLayout.LayoutParams(dp(34), dp(34)).apply {
            rightMargin = dp(8)
        })
        footer.addView(label("Ryoo Jaesang & ChoiPD", 13f, true))
        root.addView(footer)

        search.setOnClickListener {
            Toast.makeText(this, "카메라 검색 기능은 다음 단계에서 연결됩니다.", Toast.LENGTH_SHORT).show()
        }
        save.setOnClickListener {
            Toast.makeText(this, "카메라 연결 후 설정 적용 기능을 사용할 수 있습니다.", Toast.LENGTH_SHORT).show()
        }

        setContentView(ScrollView(this).apply {
            isFillViewport = true
            addView(root)
        })
    }
}
