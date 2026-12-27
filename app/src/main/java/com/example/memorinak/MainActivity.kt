package com.example.memorinak

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    val faces = listOf(
        R.drawable.card_sun,
        R.drawable.card_brain,
        R.drawable.card_note,
        R.drawable.card_candle,
        R.drawable.card_cookie,
        R.drawable.card_glasses,
        R.drawable.card_snowflake,
        R.drawable.card_umbrella
    )

    val deck = (faces + faces).shuffled()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //setContentView(R.layout.activity_main)
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.fitsSystemWindows = true

        val params = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT)
        params.weight = 1.toFloat() // единичный вес
        params.setMargins(8, 8, 8, 8)

        val cardViews = ArrayList<ImageView>()
        for (faceRes in deck) {
            cardViews.add( // вызываем конструктор для создания нового ImageView
                ImageView(this).apply {
                    setImageResource(R.drawable.card_back)
                    layoutParams = params
                    tag = faceRes
                    setOnClickListener(colorListener)
                    adjustViewBounds = true
                    setPadding(16, 16, 16, 16)
                    setBackgroundColor(Color.rgb(200, 230, 201))
                })
        }


        val rows = Array(4, { LinearLayout(this) })

        var count = 0
        for (view in cardViews) {
            val row: Int = count / 4
            rows[row].addView(view)
            count++
        }
        for (row in rows) {
            layout.addView(row)
        }
        setContentView(layout)
    }


    private suspend fun flipCard(card: ImageView) {
        val faceRes = card.tag as? Int ?: return
        card.isClickable = false
        card.setImageResource(faceRes)
        delay(1000)
        card.setImageResource(R.drawable.card_back)
        card.isClickable = true
    }

    suspend fun openCards() {

    }

    // обработчик нажатия на кнопку
    val colorListener = View.OnClickListener() {
        val card = it as? ImageView ?: return@OnClickListener
        lifecycleScope.launch { flipCard(card) }
    }
}