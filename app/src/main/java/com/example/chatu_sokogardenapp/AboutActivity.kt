package com.example.chatu_sokogardenapp

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutActivity : AppCompatActivity() {
    //    declaring a tts variable
    lateinit var tts: TextToSpeech
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetching the views by their ids
        val text = findViewById<TextView>(R.id.textspeech)
        val speakButton = findViewById<Button>(R.id.speakbutton)
//       checking if tts object is available and setting a language
        tts = TextToSpeech(this) {
            if (it == TextToSpeech.SUCCESS) {
                tts.language = Locale.US
            }
        }
//        setting the onclick listener
        speakButton.setOnClickListener {
//            fetching our text in the text view
            val settext = text.text.toString()
//            assigning tts the text to speak
            tts.speak(settext, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }

//    stopping the tts from speaking when we exit the activity/app
    override fun onDestroy() {
        tts.stop()
    tts.shutdown()
        super.onDestroy()
    }
}