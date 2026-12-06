package com.example.pgxsharp

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(16, 19, 28)
    private val panel = Color.rgb(29, 34, 47)
    private val accent = Color.rgb(91, 210, 164)
    private val muted = Color.rgb(165, 176, 194)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        scroll.setBackgroundColor(bg)

        val page = LinearLayout(this)
        page.orientation = LinearLayout.VERTICAL
        page.setPadding(20, 28, 20, 28)
        scroll.addView(page)
        setContentView(scroll)

        page.addView(label("PGX SHARP", 28, Color.WHITE, true))
        page.addView(label("Location companion • Android", 14, muted, false))

        val status = card()
        status.addView(label("SESSION STATUS", 12, muted, true))
        status.addView(label("Ready to explore", 21, accent, true))
        status.addView(label("Visual demo only. Does not change GPS.", 13, muted, false))
        page.addView(status)

        val controls = card()
        controls.addView(label("QUICK CONTROLS", 16, Color.WHITE, true))

        val row = LinearLayout(this)
        row.orientation = LinearLayout.HORIZONTAL
        row.gravity = Gravity.CENTER

        row.addView(actionButton("Map"))
        row.addView(actionButton("Joystick"))
        row.addView(actionButton("Settings"))

        controls.addView(row)
        page.addView(controls)

        val speedCard = card()
        speedCard.addView(label("MOVEMENT PRESET", 16, Color.WHITE, true))
        speedCard.addView(label("Demo speed: 1×", 14, muted, false))

        val seek = SeekBar(this)
        seek.max = 4
        speedCard.addView(seek)

        seek.setOnSeekBarChangeListener(
            object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(
                    s: SeekBar?, p: Int, user: Boolean
                ) {
                    (speedCard.getChildAt(1) as TextView).text =
                        "Demo speed: ${p + 1}×"
                }

                override fun onStartTrackingTouch(s: SeekBar?) {}
                override fun onStopTrackingTouch(s: SeekBar?) {}
            }
        )

        page.addView(speedCard)

        val saved = card()
        saved.addView(label("SAVED PLACES", 16, Color.WHITE, true))

        val place = label("No places saved yet", 14, muted, false)
        saved.addView(place)

        val add = actionButton("＋ Add demo place")
        add.setOnClickListener {
            place.text = "Demo place • Sample location"
        }

        saved.addView(add)
        page.addView(saved)
    }

    private fun card() = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(16, 16, 16, 16)
        background = android.graphics.drawable.GradientDrawable().apply {
            setColor(panel)
            cornerRadius = 22f
        }
    }

    private fun label(
        text: String, size: Int, color: Int, bold: Boolean
    ) = TextView(this).apply {
        this.text = text
        textSize = size.toFloat()
        setTextColor(color)
        if (bold) setTypeface(null, Typeface.BOLD)
        setPadding(0, 4, 0, 8)
    }

    private fun actionButton(text: String) = Button(this).apply {
        this.text = text
        isAllCaps = false
        textSize = 12f
        setTextColor(Color.WHITE)
        layoutParams = LinearLayout.LayoutParams(
            0, 52, 1f
        ).apply {
            setMargins(4, 10, 4, 4)
        }
    }
}
