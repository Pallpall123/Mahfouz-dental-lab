package com.nova.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val backgroundColor = Color.rgb(13, 14, 18)
    private val red = Color.rgb(179, 39, 43)
    private val gold = Color.rgb(212, 175, 90)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = backgroundColor
        window.navigationBarColor = backgroundColor
        window.decorView.layoutDirection = View.LAYOUT_DIRECTION_RTL

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 48, 28, 28)
            setBackgroundColor(backgroundColor)
        }

        val title = TextView(this).apply {
            text = "نــوفــا"
            textSize = 36f
            setTextColor(gold)
            gravity = Gravity.CENTER
        }
        root.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "مساعدك الشخصي الذكي"
            textSize = 17f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        val subtitleParams = matchWrap()
        subtitleParams.topMargin = 8
        root.addView(subtitle, subtitleParams)

        val orb = TextView(this).apply {
            text = "🎙"
            textSize = 54f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setBackgroundColor(red)
            contentDescription = "زر تشغيل المساعد"
        }
        val orbParams = LinearLayout.LayoutParams(190, 190)
        orbParams.gravity = Gravity.CENTER
        orbParams.topMargin = 70
        orbParams.bottomMargin = 28
        root.addView(orb, orbParams)

        val state = TextView(this).apply {
            text = "نوفا جاهز"
            textSize = 21f
            setTextColor(gold)
            gravity = Gravity.CENTER
        }
        root.addView(state, matchWrap())

        val hint = TextView(this).apply {
            text = "اضغط زر الميكروفون لبدء المرحلة التجريبية"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        val hintParams = matchWrap()
        hintParams.topMargin = 12
        root.addView(hint, hintParams)

        val commandLabel = TextView(this).apply {
            text = "ما تقوله لنوفا"
            textSize = 16f
            setTextColor(Color.WHITE)
        }
        val labelParams = matchWrap()
        labelParams.topMargin = 55
        root.addView(commandLabel, labelParams)

        val command = TextView(this).apply {
            text = "في المرحلة القادمة هنتعلم استقبال صوتك وفهم أوامرك."
            textSize = 15f
            setTextColor(Color.LTGRAY)
            setPadding(16, 18, 16, 18)
            setBackgroundColor(Color.rgb(30, 31, 37))
        }
        val commandParams = matchWrap()
        commandParams.topMargin = 12
        root.addView(command, commandParams)

        val button = Button(this).apply {
            text = "تشغيل نوفا"
            setTextColor(Color.WHITE)
            setBackgroundColor(red)
            setOnClickListener {
                state.text = "واجهة نوفا تعمل"
                hint.text = "زر التشغيل جاهز — لم نفعّل الاستماع بعد"
            }
        }
        val buttonParams = matchWrap()
        buttonParams.topMargin = 28
        root.addView(button, buttonParams)

        setContentView(root)
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )
}
