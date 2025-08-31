package com.example.hw_3_8_

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private var counter = 0
    private var increasing = true
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val counterText = findViewById<TextView>(R.id.counterText)
        val counterButton = findViewById<Button>(R.id.counterButton)

        counterText.text = counter.toString()

        counterButton.setOnClickListener {
            if (increasing) {
                counter++
                if (counter >= 10) {
                    increasing = false
                }
            } else {
                counter--
                if (counter <= 0) {
                    increasing = true
                }
            }

            counterText.text = counter.toString()
        }
    }
}
