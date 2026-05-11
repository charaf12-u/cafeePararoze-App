package com.example.app

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge

@Suppress("DEPRECATION")
class home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)


        Handler().postDelayed({
            val iten = Intent(this@home , MainActivity::class.java)
            finish()
            startActivity(iten)
        },3000)




    }
}

