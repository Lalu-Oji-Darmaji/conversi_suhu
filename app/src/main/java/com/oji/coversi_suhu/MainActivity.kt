package com.oji.coversi_suhu

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var inputCelcius: EditText
    private lateinit var btnKonversi: Button
    private lateinit var tvHasil: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputCelcius = findViewById(R.id.inputCelcius)
        btnKonversi = findViewById(R.id.btnKonversi)
        tvHasil = findViewById(R.id.tvHasil)

        btnKonversi.setOnClickListener {
            val nilaiC = inputCelcius.text.toString().trim()

            if (nilaiC.isEmpty()) {
                Toast.makeText(this, "Masukkan suhu terlebih dahulu!", Toast.LENGTH_SHORT).show()
            } else {
                try {
                    val celsius = nilaiC.toDouble()
                    val fahrenheit = (celsius * 9 / 5) + 32
                    tvHasil.text = "Hasil: %.1f °F".format(fahrenheit)
                } catch (e: NumberFormatException) {
                    Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}