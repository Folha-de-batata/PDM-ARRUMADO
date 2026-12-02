package com.example.att2_ppdm

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class PlanetaAdapter(
    private val context: Context,
    private val nomes: Array<String>,
    private val imagens: IntArray
) : BaseAdapter() {

    override fun getCount(): Int = nomes.size

    override fun getItem(position: Int): Any = nomes[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_planeta, parent, false)

        val img = view.findViewById<ImageView>(R.id.imgItemPlaneta)
        val txt = view.findViewById<TextView>(R.id.txtItemPlaneta)

        img.setImageResource(imagens[position])
        txt.text = nomes[position]

        return view
    }
}
