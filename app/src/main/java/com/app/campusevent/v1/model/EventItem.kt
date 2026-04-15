package com.app.campusevent.v1.model

data class EventItem (
    val id: Int,
    val nameEvent: String,
    val penyelenggara: String,
    val tanggal: String,
    val lokasi: String,
    val deskripsi: String,
    val imageResId: Int,
    val kategori: String
)