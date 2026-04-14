package com.app.servicehp.v1.model

data class ServiceItem(
    val id: Int,              // ID unik untuk setiap layanan
    val name: String,         // Nama layanan (contoh: Ganti Layar)
    val serviceCenter: String,// Nama tempat service
    val price: Int,           // Harga layanan
    val rating: Double,       // Rating dari pelanggan
    val description: String,  // Deskripsi layanan
    val imageResId: Int       // Resource ID untuk gambar layanan
)