package com.example.noctis

import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import android.widget.Button
import android.widget.NumberPicker
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class AdaptacionOcularActivity : AppCompatActivity() {
    private lateinit var minutosPicker: NumberPicker
    private lateinit var tiempoText: TextView
    private lateinit var iniciarButton: Button
    private lateinit var pausarButton: Button
    private var cuentaAtras: CountDownTimer? = null
    private var tiempoRestanteMs = 20 * 60_000L
    private var finCuentaAtrasMs = 0L
    private var estaEjecutandose = false
    private var resultadoEnviado = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "AdaptacionOcularActivity: onCreate")
        setContentView(R.layout.activity_adaptacion_ocular)
        minutosPicker = findViewById(R.id.pickerMinutos)
        tiempoText = findViewById(R.id.txtTiempo)
        iniciarButton = findViewById(R.id.btnIniciar)
        pausarButton = findViewById(R.id.btnPausar)
        minutosPicker.minValue = 1
        minutosPicker.maxValue = 30

        if (savedInstanceState == null) {
            val minutos = intent.getIntExtra(EXTRA_DURACION_MINUTOS, 20).coerceIn(1, 30)
            minutosPicker.value = minutos
            tiempoRestanteMs = minutos * 60_000L
        } else {
            tiempoRestanteMs = savedInstanceState.getLong(KEY_RESTANTE, 20 * 60_000L)
            finCuentaAtrasMs = savedInstanceState.getLong(KEY_FIN, 0L)
            estaEjecutandose = savedInstanceState.getBoolean(KEY_EJECUTANDO, false)
            resultadoEnviado = savedInstanceState.getBoolean(KEY_RESULTADO, false)
            if (estaEjecutandose) tiempoRestanteMs = (finCuentaAtrasMs - System.currentTimeMillis()).coerceAtLeast(0L)
        }
        actualizarTiempo()
        actualizarControles()
        iniciarButton.setOnClickListener {
            if (!estaEjecutandose && !resultadoEnviado) {
                if (tiempoRestanteMs <= 0L) tiempoRestanteMs = minutosPicker.value * 60_000L
                iniciarCuentaAtras()
            }
        }
        pausarButton.setOnClickListener { pausarCuentaAtras() }
        findViewById<Button>(R.id.btnVolver).setOnClickListener { cancelarYVolver() }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "AdaptacionOcularActivity: onStart")
        if (estaEjecutandose) {
            tiempoRestanteMs = (finCuentaAtrasMs - System.currentTimeMillis()).coerceAtLeast(0L)
            if (tiempoRestanteMs == 0L) completarAdaptacion() else lanzarTicker()
        }
        actualizarTiempo()
        actualizarControles()
    }

    private fun iniciarCuentaAtras() {
        estaEjecutandose = true
        finCuentaAtrasMs = System.currentTimeMillis() + tiempoRestanteMs
        actualizarControles()
        lanzarTicker()
    }

    private fun lanzarTicker() {
        cuentaAtras?.cancel()
        cuentaAtras = object : CountDownTimer(tiempoRestanteMs, 1000L) {
            override fun onTick(ms: Long) { tiempoRestanteMs = ms; actualizarTiempo() }
            override fun onFinish() { tiempoRestanteMs = 0L; completarAdaptacion() }
        }.start()
    }

    private fun pausarCuentaAtras() {
        if (estaEjecutandose) {
            tiempoRestanteMs = (finCuentaAtrasMs - System.currentTimeMillis()).coerceAtLeast(0L)
            cuentaAtras?.cancel(); cuentaAtras = null
            estaEjecutandose = false
            actualizarTiempo(); actualizarControles()
            Log.d(TAG, "Temporizador pausado")
        }
    }

    private fun completarAdaptacion() {
        cuentaAtras?.cancel(); cuentaAtras = null
        estaEjecutandose = false; resultadoEnviado = true; tiempoRestanteMs = 0L
        setResult(RESULT_OK)
        Log.d(TAG, "Adaptación ocular completada")
        finish()
    }

    private fun cancelarYVolver() {
        cuentaAtras?.cancel(); cuentaAtras = null
        estaEjecutandose = false
        if (!resultadoEnviado) { setResult(RESULT_CANCELED); Log.d(TAG, "Adaptación ocular cancelada") }
        finish()
    }

    private fun actualizarTiempo() {
        val total = (tiempoRestanteMs / 1000L).coerceAtLeast(0L)
        tiempoText.text = String.format(Locale.getDefault(), "%02d:%02d", total / 60L, total % 60L)
    }

    private fun actualizarControles() {
        iniciarButton.isEnabled = !estaEjecutandose && !resultadoEnviado
        pausarButton.isEnabled = estaEjecutandose
        minutosPicker.isEnabled = !estaEjecutandose && !resultadoEnviado
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putLong(KEY_RESTANTE, tiempoRestanteMs)
        outState.putLong(KEY_FIN, finCuentaAtrasMs)
        outState.putBoolean(KEY_EJECUTANDO, estaEjecutandose)
        outState.putBoolean(KEY_RESULTADO, resultadoEnviado)
        super.onSaveInstanceState(outState)
    }

    override fun onStop() {
        Log.d(TAG, "AdaptacionOcularActivity: onStop")
        // La fecha final se conserva: al volver, el tiempo transcurrido se descuenta.
        cuentaAtras?.cancel(); cuentaAtras = null
        super.onStop()
    }
    override fun onResume() { super.onResume(); Log.d(TAG, "AdaptacionOcularActivity: onResume") }
    override fun onPause() { Log.d(TAG, "AdaptacionOcularActivity: onPause"); super.onPause() }
    override fun onDestroy() { Log.d(TAG, "AdaptacionOcularActivity: onDestroy"); cuentaAtras?.cancel(); super.onDestroy() }

    companion object {
        const val EXTRA_DURACION_MINUTOS = "duracion_minutos"
        private const val TAG = "NOCTIS"
        private const val KEY_RESTANTE = "tiempo_restante"
        private const val KEY_FIN = "fin_cuenta_atras"
        private const val KEY_EJECUTANDO = "esta_ejecutandose"
        private const val KEY_RESULTADO = "resultado_enviado"
    }
}
