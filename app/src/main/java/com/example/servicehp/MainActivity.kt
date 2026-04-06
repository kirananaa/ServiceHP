package com.app.servicehp.v1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.app.servicehp.v1.databinding.ActivityMainBinding

// MainActivity adalah halaman utama setelah splash screen

class MainActivity : AppCompatActivity() {

    // Binding untuk mengakses komponen di activity_main.xml
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inisialisasi binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tampilan awal (sementara)
        binding.tvGreeting.text = "Selamat datang 👋"
        binding.tvLocation.text = "Service HP Terpercaya"

        // Hint pencarian disesuaikan
        binding.etSearch.hint = "Cari layanan servis, sparepart, atau teknisi"
    }
}