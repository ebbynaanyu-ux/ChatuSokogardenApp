 package com.example.chatu_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

 class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signup = findViewById<Button>(R.id.signup)
        signup.setOnClickListener {
            val intent = Intent(applicationContext, Signup::class.java)
            startActivity(intent)
        }
        val signin = findViewById<Button>(R.id.signin)
        signin.setOnClickListener {
            val intent = Intent (applicationContext, Signin::class.java)
            startActivity(intent)
        }

        val aboutus =findViewById<Button>(R.id.about)
        aboutus.setOnClickListener {
            val intent = Intent (applicationContext, AboutActivity::class.java)
            startActivity(intent)
        }

        val speechtext =findViewById<Button>(R.id.speechtext)
        speechtext.setOnClickListener {
            val intent = Intent(applicationContext, SpeechToTextActivity::class.java)
            startActivity(intent)
        }

//        fetching recycler view and progress bar
        val progressBar =findViewById<ProgressBar>(R.id.progressbar)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerview)

//       setting the api endpoints
        val api = "http://ebbychatu.alwaysdata.net/api/get_product_details"

//        setting the api helper
        val helper = ApiHelper(applicationContext)

//        fetching the product using the load product function
        helper.loadProducts(api,recyclerView,progressBar)

    }
}