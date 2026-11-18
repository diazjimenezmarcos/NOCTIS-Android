package com.example.noctis

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.NumberPicker
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    private lateinit var duracionPicker: NumberPicker
    private lateinit var resultadoText: TextView

    private val adaptacionLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            resultadoText.text = when (result.resultCode) {
                RESULT_OK -> getString(R.string.resultado_completada)
                RESULT_CANCELED -> getString(R.string.resultado_cancelada)
                else -> getString(R.string.resultado_sin_datos)
            }
            Log.d(TAG, "Home recibe el resultado ${result.resultCode}")
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "HomeActivity: onCreate")
        setContentView(R.layout.activity_home)
        duracionPicker = findViewById(R.id.pickerDuracionHome)
        resultadoText = findViewById(R.id.txtResultado)
        duracionPicker.minValue = 1
        duracionPicker.maxValue = 30
        duracionPicker.value = 20

        findViewById<Button>(R.id.btnMiNoche).setOnClickListener {
            startActivity(Intent(this, MiNocheActivity::class.java))
        }
        findViewById<Button>(R.id.btnAdaptacion).setOnClickListener {
            val intent = Intent(this, AdaptacionOcularActivity::class.java).apply {
                putExtra(AdaptacionOcularActivity.EXTRA_DURACION_MINUTOS, duracionPicker.value)
            }
            adaptacionLauncher.launch(intent)
        }
        findViewById<Button>(R.id.btnAcercaDe).setOnClickListener {
            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.url_proyecto)))
            startActivity(webIntent)
        }
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "HomeActivity: onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "HomeActivity: onResume") }
    override fun onPause() { Log.d(TAG, "HomeActivity: onPause"); super.onPause() }
    override fun onStop() { Log.d(TAG, "HomeActivity: onStop"); super.onStop() }
    override fun onDestroy() { Log.d(TAG, "HomeActivity: onDestroy"); super.onDestroy() }

    companion object { private const val TAG = "NOCTIS" }
}
