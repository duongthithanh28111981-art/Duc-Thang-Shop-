package com.ducthangshop.app

import android.content.Context

class SettingsManager(context: Context) {

    private val prefs = context.getSharedPreferences(
        "duc_thang_shop",
        Context.MODE_PRIVATE
    )

    fun saveBoolean(key: String, value: Boolean) {
        prefs.edit().putBoolean(key, value).apply()
    }

    fun getBoolean(key: String): Boolean {
        return prefs.getBoolean(key, false)
    }

    fun saveInt(key: String, value: Int) {
        prefs.edit().putInt(key, value).apply()
    }

    fun getInt(key: String, default: Int = 60): Int {
        return prefs.getInt(key, default)
    }

}
