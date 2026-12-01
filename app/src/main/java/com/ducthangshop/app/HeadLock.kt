package com.ducthangshop.app

import android.content.Context

class HeadLock(context: Context) {

    private val settings = SettingsManager(context)

    fun enable() {
        settings.saveBoolean("headlock", true)
    }

    fun disable() {
        settings.saveBoolean("headlock", false)
    }

    fun isEnabled(): Boolean {
        return settings.getBoolean("headlock")
    }

}
