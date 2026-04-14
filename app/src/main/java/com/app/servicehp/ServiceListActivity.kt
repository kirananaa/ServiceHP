package com.app.servicehp.v1

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.app.servicehp.v1.data.ServiceRepository
import com.app.servicehp.v1.databinding.ActivityServiceListBinding
import com.app.servicehp.v1.ui.ServiceListAdapter
import com.servicehp.v1.ServiceDetailActivity

class ServiceListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityServiceListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityServiceListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengambil data layanan dari repository
        val services = ServiceRepository.getServices()

        // Menghubungkan adapter dengan ListView
        val adapter = ServiceListAdapter(this, services)
        binding.listServices.adapter = adapter

        // Event klik item untuk membuka halaman detail
        binding.listServices.setOnItemClickListener { _, _, position, _ ->
            val item = services[position]
            val intent = Intent(this, ServiceDetailActivity::class.java)
            intent.putExtra(ServiceDetailActivity.EXTRA_SERVICE_ID, item.id)
            startActivity(intent)
        }
    }
}