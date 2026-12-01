package com.ducthangshop.app

import android.content.Context

class Sensitivity(context: Context) {

    private val settings = SettingsManager(context)

    fun enable() {
        settings.saveBoolean("sensitivity", true)
    }

    fun disable() {
        settings.saveBoolean("sensitivity", false)
    }

    fun isEnabled(): Boolean {
        return settings.getBoolean("sensitivity")
    }

}
