package com.app.campusevent.v1

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.app.campusevent.v1.adapter.EventListAdapter
import com.app.campusevent.v1.data.EventRepository

class EventListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_list)

        // Setup Toolbar/ActionBar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Semua Event"

        // Inisialisasi ListView
        val lvEvents = findViewById<ListView>(R.id.lvEvents)

        // Ambil data dari Repository
        val events = EventRepository.getEvents()
        
        // Pasang adapter
        val adapter = EventListAdapter(this, events)
        lvEvents.adapter = adapter

        // Klik item -> pindah ke detail
        lvEvents.setOnItemClickListener { _, _, position, _ ->
            val selectedEvent = events[position]
            val intent = Intent(this, DetailEventActivity::class.java)
            intent.putExtra("EVENT_ID", selectedEvent.id)
            startActivity(intent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}