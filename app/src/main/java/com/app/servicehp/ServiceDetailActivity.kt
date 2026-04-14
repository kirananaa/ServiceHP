package com.servicehp.v1

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.app.servicehp.v1.databinding.ActivityServiceDetailBinding
import com.app.servicehp.v1.data.ServiceRepository
import java.text.NumberFormat
import java.util.Locale

class ServiceDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityServiceDetailBinding
    private val rupiah = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityServiceDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengambil ID layanan dari Intent
        val serviceId = intent.getIntExtra(EXTRA_SERVICE_ID, -1)

        // Mengambil data layanan dari repository
        val service = ServiceRepository.getServiceById(serviceId)

        if (service != null) {
            binding.imgService.setImageResource(service.imageResId)
            binding.tvName.text = service.name
            binding.tvMeta.text = "${service.serviceCenter} • ⭐ ${service.rating}"
            binding.tvPrice.text = rupiah.format(service.price)
            binding.tvDesc.text = service.description
        } else {
            Toast.makeText(this, "Data layanan tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
        }

        // Aksi tombol pesan layanan
        binding.btnBookService.setOnClickListener {
            Toast.makeText(
                this,
                "Layanan '${service?.name}' berhasil dipesan!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    companion object {
        const val EXTRA_SERVICE_ID = "extra_service_id"
    }
}