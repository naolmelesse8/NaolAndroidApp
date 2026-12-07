
package com.naol.androidapp

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(22, 0, 43)
        window.navigationBarColor = Color.rgb(8, 0, 26)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(22, 0, 43),
                    Color.rgb(38, 0, 90),
                    Color.rgb(8, 0, 26)
                )
            )
        }

        val title = TextView(this).apply {
            text = "NAOL APP"
            textSize = 34f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Welcome to my first Android application!"
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 16, 0, 35)
        }

        val button = Button(this).apply {
            text = "GET STARTED"
            textSize = 16f
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                setColor(Color.rgb(108, 59, 255))
                cornerRadius = 35f
            }
            setOnClickListener {
                subtitle.text = "Your Android app is working!"
            }
        }

        root.addView(title)
        root.addView(subtitle)

        root.addView(button, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            60
        ))

        setContentView(root)
    }
}
