package com.ejemplo.listamexicoautos

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ejemplo.listamexicoautos.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val autosComunesMexico = listOf(
            Auto(modelo = "Versa", marca = "Nissan", segmento = "Sedán Subcompacto"),
            Auto(modelo = "Aveo", marca = "Chevrolet", segmento = "Sedán / Hatchback"),
            Auto(modelo = "K3", marca = "Kia", segmento = "Sedán / Cross"),
            Auto(modelo = "NP300", marca = "Nissan", segmento = "Pickup de Trabajo"),
            Auto(modelo = "CX-30", marca = "Mazda", segmento = "SUV Compacta"),
            Auto(modelo = "MG5", marca = "MG", segmento = "Sedán Subcompacto"),
            Auto(modelo = "March", marca = "Nissan", segmento = "Hatchback Urbano")
        )

        val adapter = AutoAdapter(this, autosComunesMexico)

        binding.lvAutosMexico.adapter = adapter

        binding.lvAutosMexico.setOnItemClickListener { _, _, position, _ ->

            val autoSeleccionado = autosComunesMexico[position]

            val mensaje = "Seleccionaste: ${autoSeleccionado.marca} ${autoSeleccionado.modelo} (${autoSeleccionado.segmento})"

            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
        }
    }
}
