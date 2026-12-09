package com.ejemplo.listamexicoautos

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.ejemplo.listamexicoautos.databinding.ItemAutoBinding

class AutoAdapter(
    private val context: Context,
    private val listaAutos: List<Auto>
) : BaseAdapter() {

    override fun getCount(): Int = listaAutos.size

    override fun getItem(position: Int): Auto = listaAutos[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {

        val binding: ItemAutoBinding
        val view: View

        if (convertView == null) {
            binding = ItemAutoBinding.inflate(
                LayoutInflater.from(context), parent, false
            )
            view = binding.root
            view.tag = binding
        } else {
            view = convertView
            binding = view.tag as ItemAutoBinding
        }

        val autoActual = getItem(position)

        binding.tvModelo.text = autoActual.modelo
        binding.tvDetalles.text = "${autoActual.marca} • ${autoActual.segmento}"

        return view
    }
}
