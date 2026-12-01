package com.ducthangshop.app

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.TextView
import android.widget.Toast

class AppNotification(private val context: Context) {

    fun show(message: String) {

        val density = context.resources.displayMetrics.density

        fun dp(value: Int): Int {
            return (value * density).toInt()
        }

        val text = TextView(context).apply {

            this.text = message

            textSize = 13f

            setTextColor(Color.WHITE)

            gravity = Gravity.CENTER

            setPadding(
                dp(18),
                dp(12),
                dp(18),
                dp(12)
            )

            background = GradientDrawable().apply {

                setColor(Color.rgb(205, 20, 45))

                cornerRadius = dp(25).toFloat()

            }
        }

        Toast(context).apply {

            duration = Toast.LENGTH_SHORT

            view = text

            setGravity(
                Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL,
                0,
                dp(70)
            )

            show()
        }
    }

}
