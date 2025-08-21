package com.example.ciclodevidaapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private val TAG = "SecondActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        Log.i(TAG, "onCreate chamado")

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)
        btnVoltar.setOnClickListener {
            finish() // volta para a tela anterior
        }
    }

    override fun onStart() { super.onStart(); Log.i(TAG, "onStart chamado") }
    override fun onResume() { super.onResume(); Log.i(TAG, "onResume chamado") }
    override fun onPause() { super.onPause(); Log.i(TAG, "onPause chamado") }
    override fun onStop() { super.onStop(); Log.i(TAG, "onStop chamado") }
    override fun onRestart() { super.onRestart(); Log.i(TAG, "onRestart chamado") }
    override fun onDestroy() { super.onDestroy(); Log.i(TAG, "onDestroy chamado") }
}
