package com.app.servicehp.v1

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.app.servicehp.v1.databinding.ActivityMainBinding
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Menghubungkan ke layout activity_splash.xml
        setContentView(R.layout.activity_splash)

        // Delay untuk splash screen
        Handler(Looper.getMainLooper()).postDelayed({

            // Pindah ke MainActivity
            startActivity(Intent(this, MainActivity::class.java))

            // Tutup SplashActivity agar tidak bisa kembali
            finish()

        }, 1500) // 1500 ms = 1.5 detik
    }
}