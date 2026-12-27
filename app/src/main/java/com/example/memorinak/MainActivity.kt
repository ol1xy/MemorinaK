package com.example.memorinak


import android.app.ActionBar
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.AttributeSet
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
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
        val layout = LinearLayout(applicationContext)
        layout.orientation = LinearLayout.VERTICAL

        val params = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT)
        params.weight = 1.toFloat() // единичный вес
        params.setMargins(8, 8, 8, 8)

        val cardViews = ArrayList<ImageView>()
        for (faceRes in deck) {
            cardViews.add( // вызываем конструктор для создания нового ImageView
                ImageView(applicationContext).apply {
                    setImageResource(R.drawable.card_back)
                    layoutParams = params
                    tag = faceRes
                    setOnClickListener(colorListener)
                    adjustViewBounds = true
                    setPadding(16, 16, 16, 16)
                    setBackgroundColor(Color.rgb(200, 230, 201))
                    Log.d("MEMORINA", resources.getResourceEntryName(faceRes))                })
        }



        val rows = Array(4, { LinearLayout(applicationContext) })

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

    suspend fun setBackgroundWithDelay(v: View) {
        delay(1000)
        v.setBackgroundColor(Color.YELLOW)
        delay(1000)
        v.visibility = View.INVISIBLE
        v.isClickable = false
    }

    suspend fun openCards() {

    }

    // обработчик нажатия на кнопку
    val colorListener = View.OnClickListener() {
        // запуск функции в фоновом потоке
        GlobalScope.launch(Dispatchers.Main)
        { setBackgroundWithDelay(it) }
    }
}