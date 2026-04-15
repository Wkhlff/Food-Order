package com.app.campusevent.v1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi komponen dari view_home_list_event.xml (yang di-include)
        val btnSeeAll = findViewById<Button>(R.id.btnSeeAll)
        val btnCheckEvent = findViewById<Button>(R.id.btnCheckEvent)

        // Aksi Tombol "Lihat Semua" -> Ke halaman Daftar Event
        btnSeeAll.setOnClickListener {
            val intent = Intent(this, EventListActivity::class.java)
            startActivity(intent)
        }

        // Aksi Tombol "Cek Event" -> Sekarang diubah ke halaman Daftar Event sesuai permintaan
        btnCheckEvent.setOnClickListener {
            val intent = Intent(this, EventListActivity::class.java)
            startActivity(intent)
        }
    }
}