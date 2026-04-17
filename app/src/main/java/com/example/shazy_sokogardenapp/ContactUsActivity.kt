package com.example.shazy_sokogardenapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.net.URI

class ContactUsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contact_us)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        code here
        val callBtn: Button=findViewById(R.id.call_btn)
        callBtn.setOnClickListener {
            val intent= Intent(Intent.ACTION_DIAL, Uri.parse("tel :0799470236"))
            startActivity(intent)
        }
        val smsBtn : Button=findViewById(R.id.Sms_btn)
        smsBtn.setOnClickListener {
            val intent= Intent(Intent.ACTION_SENDTO).apply {
                data= Uri.parse("smsto:0799470236")
                putExtra("sms_body","helloh this is a sent message")
            }
            startActivity(intent)
        }
        val whatsappBtn : Button=findViewById(R.id.whatsapp_btn)
        whatsappBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/079947236"))
            startActivity(intent)
        }
    }
}