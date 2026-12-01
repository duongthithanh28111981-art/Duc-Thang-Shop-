package com.ducthangshop.app

import android.content.Context

class Touch(context: Context) {

    private val settings = SettingsManager(context)

    fun enable() {
        settings.saveBoolean("touch", true)
    }

    fun disable() {
        settings.saveBoolean("touch", false)
    }

    fun isEnabled(): Boolean {
        return settings.getBoolean("touch")
    }

}
