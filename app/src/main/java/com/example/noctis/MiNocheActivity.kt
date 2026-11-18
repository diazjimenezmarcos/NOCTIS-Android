package com.example.noctis

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class MiNocheActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("NOCTIS", "MiNocheActivity: onCreate")
        setContentView(R.layout.activity_mi_noche)
    }

    override fun onStart() { super.onStart(); Log.d("NOCTIS", "MiNocheActivity: onStart") }
    override fun onResume() { super.onResume(); Log.d("NOCTIS", "MiNocheActivity: onResume") }
    override fun onPause() { Log.d("NOCTIS", "MiNocheActivity: onPause"); super.onPause() }
    override fun onStop() { Log.d("NOCTIS", "MiNocheActivity: onStop"); super.onStop() }
    override fun onDestroy() { Log.d("NOCTIS", "MiNocheActivity: onDestroy"); super.onDestroy() }
}
