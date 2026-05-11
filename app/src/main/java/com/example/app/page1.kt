package com.example.app


//import
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

class page1 : AppCompatActivity() {
    @SuppressLint("WrongViewCast", "MissingInflatedId", "ResourceType",
        "UseSwitchCompatOrMaterialCode"
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_page1)


        // les id
        val nom = findViewById<EditText>(R.id.nom)
        val num = findViewById<EditText>(R.id.num)
        val pass = findViewById<EditText>(R.id.pass)
        val Rpass = findViewById<EditText>(R.id.Rpass)
        val F = findViewById<RadioButton>(R.id.F)
        val M = findViewById<RadioButton>(R.id.M)
        val swit = findViewById<Switch>(R.id.swit)
        val btn = findViewById<Button>(R.id.valid)


        // par click sur btn valid
        btn.setOnClickListener {
            //3inda mal2 kol les inputs
            if (nom.text.isNotEmpty() && num.text.isNotEmpty() && pass.text.isNotEmpty() && Rpass.text.isNotEmpty()
                && (F.isChecked || M.isChecked) && swit.isChecked && (pass.text.toString() == Rpass.text.toString()) ){

                // ifrar l9iyam
                nom.setText("")
                num.setText("")
                pass.setText("")
                Rpass.setText("")
                swit.isChecked = false
                F.isChecked = false
                M.isChecked = false

                // inti9al ila safha page2
                val snackbar = Snackbar.make(it,"click sur OK par connecter", Snackbar.LENGTH_SHORT).setAction("ok"){
                    val iten = Intent(this, page2::class.java)
                    startActivity(iten)
                }
                //    .setActionTextColor(getColor(RED))
                //    .setBackgroundTint(getColor(BLUE))
                snackbar.show()

            }
            // 3inda mal2 les inputs ixakl 5ata2
            else {
                var msg = ""
                // 3adam mal2 les inputs
                if (nom.text.isEmpty() && num.text.isEmpty() && pass.text.isEmpty() && Rpass.text.isEmpty()
                    && (!F.isChecked || !M.isChecked) && !swit.isChecked ) {
                    msg += "Error , tout les information c'est vide"
                }
                // 3adam tahdid hal howa akbar min 18 ans
                else if (!swit.isChecked){
                    msg += "9asir"
                }
                // pass != Rpass
                else if (pass.text.toString() != Rpass.text.toString()){
                    msg += "R pass no valide"
                }

                else{
                        if (nom.text.isEmpty()){
                            msg += "nome cest vide \n"
                        }
                        if (num.text.isEmpty()){
                            msg += "nme cest vide \n"
                        }
                        if (pass.text.isEmpty()){
                            msg += "password cest vide \n"
                        }
                        if (Rpass.text.isEmpty()){
                            msg += "R password cest vide \n"
                        }
                        if (F.isChecked==false || M.isChecked==false){
                            msg += "sexe cest vide \n"
                        }
                    }
                //
                val snackbar = Snackbar.make(it, msg, Snackbar.LENGTH_SHORT)
                    .setAction("OK") {
                        Toast.makeText(this, "message", Toast.LENGTH_SHORT).show()
                    }
                //    .setActionTextColor(getColor(RED))
                //    .setBackgroundTint(getColor(BLUE))
                snackbar.show()
            }
        }
    }
}