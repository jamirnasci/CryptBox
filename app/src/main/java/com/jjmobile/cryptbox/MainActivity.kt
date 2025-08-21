package com.jjmobile.cryptbox

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.jjmobile.cryptbox.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.filesBtn.setOnClickListener {
            val filesIntent: Intent = Intent(applicationContext, FilesActivity::class.java)
            startActivity(filesIntent)
        }
        binding.generateBtn.setOnClickListener {
            val generateIntent: Intent = Intent(applicationContext, GenerateKeyActivity::class.java)
            startActivity(generateIntent)
        }
    }
}