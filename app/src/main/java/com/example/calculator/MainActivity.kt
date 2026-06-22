package com.example.calculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var tvResult: TextView
    private var firstOperand: Double = 0.0
    private var operator: String? = null
    private var isNewOp = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val mainView = findViewById<View>(R.id.main)
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
        tvResult = findViewById(R.id.tvResult)
    }

    fun onNumberClick(view: View) {
        val button = view as Button
        if (isNewOp || tvResult.text == "0") {
            tvResult.text = ""
        }
        isNewOp = false
        tvResult.append(button.text)
    }

    fun onOperatorClick(view: View) {
        val button = view as Button
        val currentText = tvResult.text.toString()
        firstOperand = currentText.toDoubleOrNull() ?: 0.0
        operator = button.text.toString()
        isNewOp = true
    }

    fun onClearClick() {
        tvResult.text = "0"
        firstOperand = 0.0
        operator = null
        isNewOp = true
    }

    fun onEqualClick() {
        val secondOperand = tvResult.text.toString().toDoubleOrNull() ?: 0.0
        val result = when (operator) {
            "+" -> firstOperand + secondOperand
            "-" -> firstOperand - secondOperand
            "*" -> firstOperand * secondOperand
            "/" -> if (secondOperand != 0.0) firstOperand / secondOperand else Double.NaN
            else -> secondOperand
        }
        tvResult.text = if (result.isNaN()) "Error" else if (result % 1 == 0.0) result.toLong().toString() else result.toString()
        isNewOp = true
    }

    fun onClearClick(view: View) {}
    fun onEqualClick(view: View) {}
}