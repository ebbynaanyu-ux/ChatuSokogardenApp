package com.example.chatu_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //        fetching the views by id
        val email =findViewById<EditText>(R.id.email)
        val password =findViewById<EditText>(R.id.password)
        val signin =findViewById<Button>(R.id.signin)

//        setting the onclick listener to the signup button
        signin.setOnClickListener {
//            set up the signup endpoint
            val api ="http://ebbychatu.alwaysdata.net/api/signin"
//            attaching user input to the variable params
            val params = RequestParams()

            params.put ("email",email.text.toString())
            params.put("password",password.text.toString())

//            posting the user input to the database
            val helper =ApiHelper(applicationContext)
            helper.post_login(api, params)
        }


    }
}