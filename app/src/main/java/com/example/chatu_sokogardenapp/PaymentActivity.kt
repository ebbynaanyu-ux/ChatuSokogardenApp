package com.example.chatu_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        retriving product name and cost from the intent
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost", 0)


//        fetching the product name and cost textview
        val txtname = findViewById<TextView>(R.id.txtproductname)
        val txtcost =findViewById<TextView>(R.id.txtproductcost)
        val txtdescription = findViewById<TextView>(R.id.txtdescription)

//        updating the textviews wth the retrieved data
        txtname.text = name
        txtcost.text ="Ksh $cost"


//        fetching the button and the edit text
        val btnpay =findViewById<Button>(R.id.pay)
        val edtphone =findViewById<EditText>(R.id.phone)

//        ssetting the onclick listener to the button
        btnpay.setOnClickListener {
            val api = "http://ebbychatu.alwaysdata.net/api/mpesa_payment"

//            adding the user input to the variable aprams
            val params = RequestParams()
            params.put("amount", cost)
            params.put("phone",edtphone.text.toString())

//            posting data to the database
            val helper = ApiHelper(applicationContext)
            helper.post(api,params)
        }

    }
}
