package com.ducthangshop.app

import android.content.Context
import android.content.Intent

class GameManager(private val context: Context) {

    val gameNames = listOf(
        "Free Fire Việt Nam",
        "Free Fire quốc tế",
        "Free Fire MAX"
    )

    private val packages = listOf(
        "com.garena.ffvn",
        "com.dts.freefireth",
        "com.dts.freefiremax"
    )

    fun openGame(index: Int): Boolean {

        val packageName = packages.getOrNull(index)
            ?: return false

        val intent = context.packageManager
            .getLaunchIntentForPackage(packageName)
            ?: return false

        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

        context.startActivity(intent)

        return true
    }

}
