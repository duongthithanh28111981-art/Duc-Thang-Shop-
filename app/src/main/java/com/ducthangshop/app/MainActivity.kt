package com.ducthangshop.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val red = Color.rgb(205, 20, 45)
    private val darkRed = Color.rgb(145, 5, 25)
    private val pale = Color.rgb(250, 242, 244)

    private lateinit var body: LinearLayout

    private var selectedGame = 0

    private lateinit var settings: SettingsManager
    private lateinit var touch: Touch
    private lateinit var sensitivity: Sensitivity
    private lateinit var crosshair: Crosshair
    private lateinit var drag: Drag
    private lateinit var headLock: HeadLock
    private lateinit var gameManager: GameManager
    private lateinit var notification: AppNotification

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            settings = SettingsManager(this)
            touch = Touch(this)
            sensitivity = Sensitivity(this)
            crosshair = Crosshair(this)
            drag = Drag(this)
            headLock = HeadLock(this)
            gameManager = GameManager(this)
            notification = AppNotification(this)

            window.statusBarColor = darkRed
            window.navigationBarColor = darkRed

            createLayout()
            showHome()

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(
                this,
                "Không thể khởi tạo ứng dụng",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    private fun rounded(
        color: Int,
        radius: Int
    ): GradientDrawable {

        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radius).toFloat()
        }
    }

    private fun createLayout() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(12), dp(22), dp(12), dp(20))
            background = rounded(red, 0)
        }

        val title = TextView(this).apply {
            text = "DUC THANG SHOP"
            textSize = 25f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
        }

        val subtitle = TextView(this).apply {
            text = "GAME PROFILE"
            textSize = 12f
            setTextColor(Color.WHITE)
        }

        header.addView(title)
        header.addView(subtitle)
        root.addView(header)

        val tabs = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(dp(6), dp(8), dp(6), dp(4))
        }

        tabs.addView(
            createButton("TRANG CHỦ") {
                showHome()
            },
            LinearLayout.LayoutParams(0, dp(46), 1f)
        )

        tabs.addView(
            createButton("TOUCH GAME") {
                showTouchGame()
            },
            LinearLayout.LayoutParams(0, dp(46), 1f)
        )

        root.addView(tabs)

        val scroll = ScrollView(this)

        body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(4), dp(12), dp(14))
        }

        scroll.addView(body)

        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        val footer = TextView(this).apply {
            text = "DUC THANG SHOP • V1.0"
            gravity = Gravity.CENTER
            setTextColor(Color.GRAY)
            textSize = 11f
            setPadding(0, dp(10), 0, dp(10))
        }

        root.addView(footer)

        setContentView(root)
    }

    private fun createButton(
        label: String,
        action: () -> Unit
    ): Button {

        return Button(this).apply {

            text = label
            textSize = 12f
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = rounded(red, 28)

            setOnClickListener {
                action()
            }
        }
    }

    private fun addHeading(text: String) {

        body.addView(
            TextView(this).apply {
                this.text = text
                textSize = 17f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(darkRed)
                setPadding(
                    dp(4),
                    dp(12),
                    dp(4),
                    dp(8)
                )
            }
        )
    }

    private fun createCard(): LinearLayout {

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(
                dp(12),
                dp(8),
                dp(12),
                dp(8)
            )
            background = rounded(pale, 18)
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        params.setMargins(0, dp(4), 0, dp(8))

        body.addView(card, params)

        return card
    }

    private fun addToggle(
        parent: LinearLayout,
        label: String,
        checked: Boolean,
        save: (Boolean) -> Unit
    ) {

        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val title = TextView(this).apply {
            text = label
            textSize = 14f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.BLACK)
        }

        row.addView(
            title,
            LinearLayout.LayoutParams(
                0,
                dp(50),
                1f
            )
        )

        val toggle = Switch(this).apply {

            isChecked = checked

            setOnCheckedChangeListener { _, value ->
                save(value)

                notification.show(
                    "$label ${if (value) "đã bật" else "đã tắt"}"
                )
            }
        }

        row.addView(toggle)
        parent.addView(row)

        parent.addView(
            View(this).apply {
                setBackgroundColor(Color.LTGRAY)
            },
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(1)
            )
        )
    }

    private fun showHome() {

        body.removeAllViews()

        addHeading("MENU PATCH")

        val card = createCard()

        addToggle(
            card,
            "Tối Ưu Touch",
            touch.isEnabled()
        ) {
            if (it) touch.enable() else touch.disable()
        }

        addToggle(
            card,
            "Tối Ưu Nhạy Màn",
            sensitivity.isEnabled()
        ) {
            if (it) sensitivity.enable()
            else sensitivity.disable()
        }

        addToggle(
            card,
            "Tối Ưu Tâm Súng",
            crosshair.isEnabled()
        ) {
            if (it) crosshair.enable()
            else crosshair.disable()
        }

        addHeading("CHỌN GAME")

        val gameCard = createCard()

        val spinner = Spinner(this)

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            gameManager.gameNames
        ).also {
            it.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
            )
        }

        selectedGame = settings.getInt("game", 0)
            .coerceIn(0, gameManager.gameNames.lastIndex)

        spinner.setSelection(selectedGame)

        spinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onNothingSelected(
                    parent: AdapterView<*>?
                ) {}

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    selectedGame = position
                    settings.saveInt("game", position)
                }
            }

        gameCard.addView(spinner)

        body.addView(
            createButton("ÁP DỤNG & MỞ GAME") {

                settings.saveInt("game", selectedGame)

                val opened = gameManager.openGame(selectedGame)

                if (!opened) {
                    notification.show(
                        "Không tìm thấy game đã cài"
                    )
                } else {
                    notification.show("Đang mở game")
                }
            }
        )

        body.addView(
            TextView(this).apply {
                text = "Các công tắc lưu hồ sơ trong ứng dụng, không tự thay đổi cài đặt hệ thống hoặc mã game."
                textSize = 12f
                setTextColor(Color.DKGRAY)
                setPadding(
                    dp(6),
                    dp(12),
                    dp(6),
                    dp(8)
                )
            }
        )
    }

    private fun showTouchGame() {

        body.removeAllViews()

        addHeading("TOUCH GAME")

        val dragCard = createCard()

        dragCard.addView(
            TextView(this).apply {
                text = "DRAG"
                textSize = 17f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(red)
            }
        )

        val value = TextView(this).apply {
            gravity = Gravity.CENTER
            textSize = 22f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(red)
        }

        val seekBar = SeekBar(this).apply {
            max = 100
            progress = drag.getValue()
        }

        value.text = "${seekBar.progress}%"

        seekBar.setOnSeekBarChangeListener(

            object : SeekBar.OnSeekBarChangeListener {

                override fun onProgressChanged(
                    seekBar: SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    value.text = "$progress%"

                    if (fromUser) {
                        drag.setValue(progress)
                    }
                }

                override fun onStartTrackingTouch(
                    seekBar: SeekBar?
                ) {}

                override fun onStopTrackingTouch(
                    seekBar: SeekBar?
                ) {
                    notification.show(
                        "Đã lưu Drag ${seekBar?.progress ?: 60}%"
                    )
                }
            }
        )

        dragCard.addView(value)
        dragCard.addView(seekBar)

        addHeading("HEADLOCK")

        val headCard = createCard()

        addToggle(
            headCard,
            "HeadLock",
            headLock.isEnabled()
        ) {
            if (it) headLock.enable()
            else headLock.disable()
        }

        body.addView(
            TextView(this).apply {
                text = "Drag và HeadLock chỉ lưu hồ sơ trong ứng dụng; không tự động ngắm hoặc khóa mục tiêu trong game."
                textSize = 12f
                setTextColor(Color.DKGRAY)
                setPadding(
                    dp(6),
                    dp(10),
                    dp(6),
                    dp(10)
                )
            }
        )

        body.addView(
            createButton("LƯU CÀI ĐẶT") {
                drag.setValue(seekBar.progress)
                notification.show("Đã lưu Touch Game")
            }
        )
    }
}
