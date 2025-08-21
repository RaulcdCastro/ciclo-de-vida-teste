package com.example.ciclodevidaapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.i(TAG, "onCreate chamado")

        val btnIrSegunda = findViewById<Button>(R.id.btnIrSegunda)
        btnIrSegunda.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onStart() { super.onStart(); Log.i(TAG, "onStart chamado") }
    override fun onResume() { super.onResume(); Log.i(TAG, "onResume chamado") }
    override fun onPause() { super.onPause(); Log.i(TAG, "onPause chamado") }
    override fun onStop() { super.onStop(); Log.i(TAG, "onStop chamado") }
    override fun onRestart() { super.onRestart(); Log.i(TAG, "onRestart chamado") }
    override fun onDestroy() { super.onDestroy(); Log.i(TAG, "onDestroy chamado") }
}
