package com.app.campusevent.v1

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.app.campusevent.v1.data.EventRepository
import com.app.campusevent.v1.model.EventItem
import com.google.android.material.button.MaterialButton

class DetailEventActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_event)

        // Setup ActionBar (Tombol Back)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Detail Event"

        // Mendapatkan ID Event dari Intent
        val eventId = intent.getIntExtra("EVENT_ID", -1)
        val event = EventRepository.getEventById(eventId)

        if (event != null) {
            displayEventDetails(event)
        } else {
            Toast.makeText(this, "Data event tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun displayEventDetails(event: EventItem) {
        // Inisialisasi View
        val imgDetail = findViewById<ImageView>(R.id.imgEventDetail)
        val tvKategori = findViewById<TextView>(R.id.tvKategori)
        val tvName = findViewById<TextView>(R.id.tvEventNameDetail)
        val tvOrganizer = findViewById<TextView>(R.id.tvOrganizerDetail)
        val tvDate = findViewById<TextView>(R.id.tvDateDetail)
        val tvLocation = findViewById<TextView>(R.id.tvLocationDetail)
        val tvDesc = findViewById<TextView>(R.id.tvDescriptionDetail)
        val btnRegister = findViewById<MaterialButton>(R.id.btnRegister)

        // Isi Data ke View
        imgDetail.setImageResource(event.imageResId)
        tvKategori.text = event.kategori
        tvName.text = event.nameEvent
        tvOrganizer.text = event.penyelenggara
        tvDate.text = event.tanggal
        tvLocation.text = event.lokasi
        tvDesc.text = event.deskripsi

        // Aksi Tombol Daftar
        btnRegister.setOnClickListener {
            Toast.makeText(this, "Berhasil mendaftar di: ${event.nameEvent}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}