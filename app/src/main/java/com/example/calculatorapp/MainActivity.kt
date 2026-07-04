package com.example.calculatorapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    var num1: EditText? = null
    var num2: EditText? = null
    var result: TextView? = null
    var addBtn: Button? = null
    var subBtn: Button? = null
    var mulBtn: Button? = null
    var divBtn: Button? = null

    @Override
    protected fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        num1 = findViewById(R.id.num1)
        num2 = findViewById(R.id.num2)
        result = findViewById(R.id.result)

        addBtn = findViewById(R.id.addBtn)
        subBtn = findViewById(R.id.subBtn)
        mulBtn = findViewById(R.id.mulBtn)
        divBtn = findViewById(R.id.divBtn)

        addBtn.setOnClickListener({ v -> calculate("+") })
        subBtn.setOnClickListener({ v -> calculate("-") })
        mulBtn.setOnClickListener({ v -> calculate("*") })
        divBtn.setOnClickListener({ v -> calculate("/") })
    }

    fun calculate(op: String) {
        val a: Double = Double.parseDouble(num1.getText().toString())
        val b: Double = Double.parseDouble(num2.getText().toString())
        var r = 0.0

        when (op) {
            "+" -> r = a + b
            "-" -> r = a - b
            "*" -> r = a * b
            "/" -> r = if (b != 0.0) a / b else 0.0
        }

        result.setText("Result: " + r)
    }
}