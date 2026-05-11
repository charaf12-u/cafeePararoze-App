package com.example.app

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.content.Intent
import java.util.Calendar
import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.MotionEvent
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar


class page2 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId", "ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_page2)


        // idhar menu dans toolbar
        val tool = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(tool)

        //idhar menu contextuel par click sur text
        val tex = findViewById<TextView>(R.id.tex)
        registerForContextMenu(tex)

        // aprer clicker sur limage
        val img = findViewById<ImageView>(R.id.img)

        img.setOnTouchListener{ view , motionEvent ->
            when(motionEvent.action){
                MotionEvent.ACTION_DOWN -> img.animate().apply { scaleX(2f) ; rotation(360f)}
                MotionEvent.ACTION_UP -> img.animate().apply { duration=1000 ; img.scaleX = 1f ; img.rotation = 0f }
            }
            true
        }




    // date pikers

    val date = findViewById<TextView>(R.id.date)
    date.setOnClickListener {
        startActivity(Intent(this,page3::class.java))
    }

}

    // create option  menu
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_toolbar,menu)
        return true
    }

    // create context menu
    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        // idhar le menu
        menuInflater.inflate(R.menu.menus_contextuels,menu)
    }


    // par click dans item menu context
    override fun onContextItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.sup -> {





                // alert dialog par supprimer
                val builed = AlertDialog.Builder(this,R.style.alertDialog)
                builed.setTitle("Supprimer")
                builed.setMessage("par supprimer clicker sur OK")
                builed.setPositiveButton("OK"){ dialog , _ ->

                    Toast.makeText(this,"c'est Supprimer",Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }
                builed.setPositiveButton("ANNULER"){ dialog , _ ->

                    Toast.makeText(this,"c'est annuler",Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }

                val alertDialog = builed.create()
                alertDialog.show()
            }
            R.id.ajout -> {
                // alert dialog par ajouter
                val builed = AlertDialog.Builder(this,R.style.alertDialog)
                builed.setTitle("Ajouter")
                builed.setMessage("par ajouter clicker sur OK")
                builed.setPositiveButton("OK"){ dialog , _ ->

                    Toast.makeText(this,"c'est ajouter",Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }
                builed.setPositiveButton("ANNULER"){ dialog , _ ->

                    Toast.makeText(this,"c'est annuler",Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }

                val alertDialog = builed.create()
                alertDialog.show()
            }
        }
        return super.onContextItemSelected(item)
    }




    // par clicker on item
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.quiter -> finishAffinity()
            R.id.parametre -> Toast.makeText(this , "parametre", Toast.LENGTH_LONG).show()
            R.id.apropose -> Toast.makeText(this , "A propose", Toast.LENGTH_SHORT).show()
        }
        return super.onOptionsItemSelected(item)
    }


}



