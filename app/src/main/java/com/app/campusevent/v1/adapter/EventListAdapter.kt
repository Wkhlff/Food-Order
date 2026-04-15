package com.app.campusevent.v1.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.app.campusevent.v1.R
import com.app.campusevent.v1.model.EventItem

class EventListAdapter(
    context: Context,
    private val items: List<EventItem>
) : ArrayAdapter<EventItem>(context, 0, items) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var itemView = convertView
        
        // Menginisialisasi view jika belum ada (recycling view)
        if (itemView == null) {
            itemView = LayoutInflater.from(context).inflate(R.layout.item_event_row, parent, false)
        }

        // Mendapatkan data event berdasarkan posisi
        val event = items[position]

        // Mencari referensi komponen di dalam item_event_row.xml
        val imgEvent = itemView!!.findViewById<ImageView>(R.id.imgEvent)
        val tvEventName = itemView.findViewById<TextView>(R.id.tvEventName)
        val tvOrganizer = itemView.findViewById<TextView>(R.id.tvOrganizer)
        val tvDate = itemView.findViewById<TextView>(R.id.tvDate)

        // Mengisi data ke dalam komponen UI
        imgEvent.setImageResource(event.imageResId)
        tvEventName.text = event.nameEvent
        tvOrganizer.text = event.penyelenggara
        tvDate.text = event.tanggal

        return itemView
    }
}