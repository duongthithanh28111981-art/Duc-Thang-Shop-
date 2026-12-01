package com.ducthangshop.app

import android.content.Context

class Crosshair(context: Context) {

    private val settings = SettingsManager(context)

    fun enable() {
        settings.saveBoolean("crosshair", true)
    }

    fun disable() {
        settings.saveBoolean("crosshair", false)
    }

    fun isEnabled(): Boolean {
        return settings.getBoolean("crosshair")
    }

}
