package com.example.att2_ppdm

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PlanetaDetalhesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_planeta_detalhes)

        val imgPlaneta = findViewById<ImageView>(R.id.imgDetalhePlaneta)
        val txtNome = findViewById<TextView>(R.id.txtDetalheNome)
        val txtDescricao = findViewById<TextView>(R.id.txtDetalheDescricao)

        val nome = intent.getStringExtra("NOME")
        val imagemId = intent.getIntExtra("IMAGEM", 0)
        val descricao = intent.getStringExtra("DESCRICAO")

        txtNome.text = nome
        imgPlaneta.setImageResource(imagemId)
        txtDescricao.text = descricao
    }
}