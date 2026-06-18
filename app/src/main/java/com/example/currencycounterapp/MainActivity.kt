package com.example.currencycounterapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // Declaring Variables
    lateinit var titleTextView: TextView
    lateinit var resultTextView: TextView
    lateinit var myEditText: EditText
    lateinit var convertButton: Button



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Initialization of Variables
        titleTextView = findViewById(R.id.textView)
        resultTextView = findViewById(R.id.result_Text)
        myEditText = findViewById(R.id.edittext)
        convertButton= findViewById(R.id.convert_btn)

        convertButton.setOnClickListener {
            var enteredUsd: String = myEditText.text.toString()
            var enteredUsdDouble: Double = enteredUsd.toDouble()

            var pkr =  makeConversion(enteredUsdDouble)

            resultTextView.text = "$pkr Pkr"

        }

    }

    fun makeConversion (pkr: Double):Double{
       // var euros: Double = usd*0.94

        return pkr*280
    }
}