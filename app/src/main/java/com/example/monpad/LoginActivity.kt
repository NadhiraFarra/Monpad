package com.example.monpad

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnMasuk: Button = findViewById(R.id.btnMasuk)
        btnMasuk.setOnClickListener {
            Toast.makeText(this, "Login berhasil", Toast.LENGTH_SHORT).show()
        }
    }
}


