package com.example.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val conextion = findViewById<Button>(R.id.conextion)
        val numero = findViewById<EditText>(R.id.ednum)
        val passWord = findViewById<EditText>(R.id.edpass)
        val créet = findViewById<TextView>(R.id.crée_connt)


        créet.setOnClickListener{
            val iten = Intent (this,page1::class.java)
            startActivity(iten)
        }


        conextion.setOnClickListener {

            val num ="06000000"
            val pass="charaf"

            if((numero.text.toString() != num) || (passWord.text.toString() != pass)){
                var message =""

                if((numero.text.toString() != num) && (passWord.text.toString() != pass)){
                    message=message+"numero and password no correct"
                }else{
                    if (numero.text.toString() != num)
                        message=message+"numero no correct"
                    message=message+"password no correct"
                }
                Toast.makeText(this,message, Toast.LENGTH_SHORT).show()

            }else{
                val iten = Intent (this,page2::class.java)
                startActivity(iten)
            }
        }
    }
}