package com.ducthangshop.app

import android.content.Context

class Drag(context: Context) {

    private val settings = SettingsManager(context)

    fun setValue(value: Int) {
        settings.saveInt(
            "drag",
            value.coerceIn(0, 100)
        )
    }

    fun getValue(): Int {
        return settings.getInt("drag", 60)
    }

}
