package com.app.servicehp.v1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.app.servicehp.v1.databinding.ActivityMainBinding
import android.content.Intent

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate layout
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
    }

    private fun setupUI() {
        // Greeting
        binding.incHeader.tvGreeting.text = "Selamat datang 👋"
        binding.incHeader.tvLocation.text = "Service HP Terpercaya"

        // Hint pencarian disesuaikan
        binding.incSearch.etSearch.hint = "Cari layanan servis, sparepart, atau teknisi"

        binding.incPromo.btnExplore.setOnClickListener {
            startActivity(Intent(this, ServiceListActivity::class.java))
        }

    }
}