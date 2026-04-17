package com.example.shazy_sokogardenapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutUsActivity : AppCompatActivity() {
    lateinit var tts: TextToSpeech
    lateinit var speechtxt: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val AboutTxt: TextView = findViewById(R.id.About_Us)
        val ListenBtn: Button = findViewById(R.id.ListenBtn)

//        intialize the tts
        tts = TextToSpeech(this) {
            if (it == TextToSpeech.SUCCESS) {
                tts.language = Locale.US
            }
        }
//        end of tts initialization
//        onclick listener for listen btn
        ListenBtn.setOnClickListener {
            val text = AboutTxt.text
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        }
        val speakBtn: Button = findViewById(R.id.speakBtn)
        speechtxt = findViewById(R.id.speech)
        speakBtn.setOnClickListener {
            speakNow()
        }
    }

    //    stop the tts from speaking after closing
    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }

    private fun speakNow() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
        intent.putExtra(
            RecognizerIntent.EXTRA_LANGUAGE_MODEL,
            RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
        )
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
        intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak now....")

        try {
            startActivityForResult(intent, 100)

        } catch (e: Exception) {
            Toast.makeText(this, "Speech recognition is not supported", Toast.LENGTH_LONG).show()
        }
    }

    //capture the speech user entered
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)


        if (requestCode == 100 && resultCode == Activity.RESULT_OK && data != null) {
            val result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            speechtxt.text = result?.get(0) ?: "could not recognize speech"
        }
    }
}