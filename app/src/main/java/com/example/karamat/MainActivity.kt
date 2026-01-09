package com.example.karamat

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView
import android.widget.Button

 class MainActivity : AppCompatActivity() {

    data class Card(val q: String, val a: String)

    private val cards = listOf(
        Card("Which is the Best Hostel?", "Saroj"),
        Card("Number of subjects in first semester?", "6"),
        Card("Language Used?", "Kotlin"),
        Card("2+2?","5"),
        Card("Built using?","Andriod Studio")
    )

    private var index = 0
    private var showingAnswer = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val heading = findViewById<TextView>(R.id.textView)
        val cardText = findViewById<TextView>(R.id.textView2)
        val showAnswerBtn = findViewById<Button>(R.id.button)
        val nextBtn = findViewById<Button>(R.id.button2)

        fun render() {
            val card = cards[index]
            if (showingAnswer) {
                cardText.text = card.a
                heading.text = "Answer:"
            } else {
                cardText.text = card.q
                heading.text = "Question:"
            }
        }


        render()

        showAnswerBtn.setOnClickListener {
            showingAnswer = true
            render()
        }

        nextBtn.setOnClickListener {
            index = (index + 1) % cards.size
            showingAnswer = false
            render()
        }
    }
}
