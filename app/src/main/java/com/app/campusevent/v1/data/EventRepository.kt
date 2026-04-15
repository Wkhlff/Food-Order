package com.app.campusevent.v1.data

import com.app.campusevent.v1.model.EventItem
import com.app.campusevent.v1.R

object EventRepository {
    fun getEvents(): List<EventItem> {
        return listOf(
            EventItem(
                id = 1,
                nameEvent = "Seminar Artificial Intelligence",
                penyelenggara = "Himpunan Mahasiswa Informatika",
                tanggal = "12 Oktober 2026",
                lokasi = "Aula Utama Gedung A",
                deskripsi = "Seminar mendalam mengenai perkembangan AI di dunia industri dan bagaimana mahasiswa dapat mempersiapkan diri menghadapi era otomatisasi.",
                kategori = "Seminar",
                imageResId = R.drawable.event_1
            ),
            EventItem(
                id = 2,
                nameEvent = "Workshop UI/UX Design",
                penyelenggara = "Creative Media Club",
                tanggal = "15 Oktober 2026",
                lokasi = "Lab Komputer Terpadu",
                deskripsi = "Belajar dasar-dasar desain antarmuka pengguna (UI) dan pengalaman pengguna (UX) menggunakan alat desain modern.",
                kategori = "Workshop",
                imageResId = R.drawable.event_2
            ),
            EventItem(
                id = 3,
                nameEvent = "Campus Music Festival",
                penyelenggara = "Unit Kegiatan Seni",
                tanggal = "20 Oktober 2026",
                lokasi = "Lapangan Parkir Timur",
                deskripsi = "Festival musik tahunan yang menampilkan band lokal kampus dan bintang tamu spesial. Terbuka untuk seluruh mahasiswa.",
                kategori = "Festival",
                imageResId = R.drawable.event_3
            ),
            EventItem(
                id = 4,
                nameEvent = "Turnamen Futsal Rektor Cup",
                penyelenggara = "UKM Olahraga",
                tanggal = "25 - 28 Oktober 2026",
                lokasi = "Gelanggang Olahraga Kampus",
                deskripsi = "Turnamen futsal bergengsi antar fakultas untuk memperebutkan piala bergilir Rektor.",
                kategori = "Olahraga",
                imageResId = R.drawable.event_4
            )
        )
    }

     // Mencari data event berdasarkan ID uniknya.

    fun getEventById(id: Int): EventItem? {
        return getEvents().find { it.id == id }
    }
}