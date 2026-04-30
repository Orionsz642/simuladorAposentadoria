package com.orionsz642.simuladoraposentadoria

import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.orionsz642.simuladoraposentadoria.databinding.ActivityMainBinding

private lateinit var binding: ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val array: Array<String> = arrayOf("Masculino", "Feminino")

        val adapter = ArrayAdapter<Any?>(this, android.R.layout.simple_spinner_item, array)

        binding.sexo.adapter = adapter

        binding.botao.setOnClickListener {
            val idade = binding.valor.text.toString().toIntOrNull()

            if (idade != null) {
                val sexo = binding.sexo.selectedItem
                var resultado: Int

                if (sexo == "Masculino") {
                    resultado = 65 - idade
                } else {
                    resultado = 62 - idade
                }

                if (resultado > 0) {
                    binding.show.text = "Faltam ${resultado} anos para se aposentar"
                } else {
                    binding.show.text = "Você pode se aposentar!"
                }
            } else {
                binding.show.text = "Digite uma idade válida"
            }
        }
    }
}