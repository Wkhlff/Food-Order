package com.app.campusevent.v1

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Menampilkan layout splash screen yang berisi logo dan tagline
        setContentView(R.layout.activity_splash)

        // Handler digunakan untuk menjalankan kode setelah jeda waktu tertentu
        // Looper.getMainLooper() memastikan kode dijalankan di thread utama (UI Thread)
        Handler(Looper.getMainLooper()).postDelayed({
            // Berpindah dari SplashActivity ke MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            
            // Menutup SplashActivity agar saat pengguna menekan tombol back, 
            // mereka tidak kembali ke layar splash
            finish()
        }, 2000) // 2000 milidetik = 2 detik
    }
}