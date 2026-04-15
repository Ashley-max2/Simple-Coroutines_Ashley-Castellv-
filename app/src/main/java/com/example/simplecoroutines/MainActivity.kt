package com.example.simplecoroutines

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var tvEstat: TextView
    private lateinit var btnDescarregar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvEstat = findViewById(R.id.tvEstat)
        btnDescarregar = findViewById(R.id.btnDescarregar)

        btnDescarregar.setOnClickListener {
            iniciarDescarrega()
        }
    }

    private fun iniciarDescarrega() {
        // Desactivem el botó per evitar múltiples clics
        btnDescarregar.isEnabled = false

        // Actualitzem la UI al fil principal (Dispatchers.Main)
        tvEstat.text = "Descarregant..."

        CoroutineScope(Dispatchers.Main).launch {

            // Simulem la descàrrega en un fil secundari (Dispatchers.IO)
            withContext(Dispatchers.IO) {
                val delayAleatori = (2000L..5000L).random()
                delay(delayAleatori)
            }

            // Un cop finalitzada la descàrrega, actualitzem la UI (tornem al Main)
            tvEstat.text = "Descarregat correctament!"
            btnDescarregar.isEnabled = true
        }
    }
}
