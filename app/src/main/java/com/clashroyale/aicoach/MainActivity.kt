
package com.clashroyale.aicoach

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(32, 40, 32, 40)
        layout.setBackgroundColor(Color.rgb(18, 24, 38))

        val title = TextView(this)
        title.text = "CLASH ROYALE AI COACH"
        title.textSize = 26f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Yapay zekâ destekli savaş koçun"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "Savaş analizine hazır!"
        status.textSize = 18f
        status.setTextColor(Color.GREEN)
        status.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "EKRAN ANALİZİNİ BAŞLAT"

        button.setOnClickListener {
            status.text = "Canlı analiz özelliği hazırlanıyor..."
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
