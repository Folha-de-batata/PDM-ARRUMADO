package com.example.att1_ppdm

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalhesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes)

        val txtNome = findViewById<TextView>(R.id.txtNome)
        val txtDetalhe = findViewById<TextView>(R.id.txtDetalhe)

        val nome = intent.getStringExtra("NOME")
        val detalhe = intent.getStringExtra("DETALHE")

        txtNome.text = nome
        txtDetalhe.text = detalhe
    }
}