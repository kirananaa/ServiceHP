package com.app.servicehp.v1.data

import com.app.servicehp.v1.R
import com.app.servicehp.v1.model.ServiceItem

object ServiceRepository {

    // Mengembalikan daftar layanan service HP
    fun getServices(): List<ServiceItem> {
        return listOf(
            ServiceItem(
                id = 1,
                name = "Ganti Layar",
                serviceCenter = "Service HP Jaya",
                price = 350000,
                rating = 4.8,
                description = "Penggantian layar LCD/AMOLED dengan kualitas original dan pemasangan oleh teknisi berpengalaman.",
                imageResId = R.drawable.ganti_layar
            ),
            ServiceItem(
                id = 2,
                name = "Ganti Baterai",
                serviceCenter = "Teknisi Andalan",
                price = 150000,
                rating = 4.6,
                description = "Penggantian baterai dengan performa tahan lama dan garansi service.",
                imageResId = R.drawable.ganti_baterai
            ),
            ServiceItem(
                id = 3,
                name = "Perbaikan Charging",
                serviceCenter = "FixPhone Center",
                price = 100000,
                rating = 4.5,
                description = "Perbaikan kerusakan pada port pengisian daya agar proses charging kembali normal.",
                imageResId = R.drawable.perbaikan_charging
            ),
            ServiceItem(
                id = 4,
                name = "Perbaikan Speaker",
                serviceCenter = "SmartFix",
                price = 90000,
                rating = 4.3,
                description = "Perbaikan atau penggantian speaker yang rusak sehingga suara kembali jernih.",
                imageResId = R.drawable.perbaikan_speaker
            )
        )
    }

    // Mengambil data layanan berdasarkan ID
    fun getServiceById(id: Int): ServiceItem? {
        return getServices().find { it.id == id }
    }
}