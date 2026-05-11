package com.example.app

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Calendar

class page3 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_page3)


        // date pikers
        val c = Calendar.getInstance()
        val month = c.get(Calendar.MONTH)
        val day = c.get(Calendar.DAY_OF_MONTH)
        val your = c.get(Calendar.YEAR)
        val heur = c.get(Calendar.HOUR_OF_DAY)
        val min = c.get(Calendar.MINUTE)



        val date = findViewById<EditText>(R.id.edit)
        date.setOnClickListener {
            val dpd = DatePickerDialog(this,  { _, year, month, day ->
                date.setText("$day/${month + 1}/$year")
            }, your, month, day)
            dpd.show()
        }

        val time = findViewById<EditText>(R.id.edTime)
        time.setOnClickListener {
            val time = TimePickerDialog(this,  { _, heur , minit ->
                time.setText(String.format("%02d:%02d",heur,minit))
            }, heur,min,true)
            time.show()
        }


    }
}