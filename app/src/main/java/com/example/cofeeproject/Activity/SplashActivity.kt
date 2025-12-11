package com.example.cofeeproject.Activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.cofeeproject.databinding.ActivitySplashBinding
import android.content.Intent

class SplashActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySplashBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
            binding= ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.stratBtn.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

    }
}