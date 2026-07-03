package com.example.conterapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtCounter = findViewById<TextView>(R.id.txtCounter)
        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMinus = findViewById<Button>(R.id.btnMinus)
        val btnReset = findViewById<Button>(R.id.btnReset)

        btnPlus.setOnClickListener {
            counter++
            txtCounter.text = counter.toString()
        }

        btnMinus.setOnClickListener {
            if (counter > 0) {
                counter--
                txtCounter.text = counter.toString()
            }
        }

        btnReset.setOnClickListener {
            counter = 0
            txtCounter.text = counter.toString()
        }
    }
}