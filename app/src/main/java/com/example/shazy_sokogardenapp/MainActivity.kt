package com.example.shazy_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdActivity
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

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

        MobileAds.initialize(applicationContext)
//        variables
        val adRequest= AdRequest.Builder().build()
        val adView: AdView=findViewById(R.id.adview)
        adView.loadAd(adRequest)

        val signUpBtn: Button =findViewById(R.id.Sign_Up)
        signUpBtn.setOnClickListener {
            val intent= Intent(applicationContext,SignupActivity::class.java)
            startActivity(intent)
        }
        val signinBtn : Button =findViewById(R.id.sign_in)
        signinBtn.setOnClickListener {
            val intent = Intent(applicationContext, SigninActivity::class.java)
            startActivity(intent)
        }
//        ABOUT US BTN
        val aboutBtn : Button =findViewById(R.id.About_Us)
        aboutBtn.setOnClickListener {
            startActivity(Intent(applicationContext, AboutUsActivity::class.java))
        }
//        contact us
        val contactBtn : Button=findViewById(R.id.Contact_us)
        contactBtn.setOnClickListener {
            startActivity(Intent(applicationContext, ContactUsActivity::class.java))
        }
//        logoutbtn
        val logoutBtn : Button=findViewById(R.id.Log_Out)
        logoutBtn.setOnClickListener {

            getSharedPreferences("user_session",MODE_PRIVATE).edit().clear().apply()
            recreate()
        }
//        end of logoutbtn
        val prefs=getSharedPreferences("user_session",MODE_PRIVATE)
        val username=prefs.getString("username", "")
        val usernameTxt : TextView=findViewById(R.id.username_txt)
        if (username=="") {
            logoutBtn.visibility = View.GONE
            usernameTxt.visibility = View.GONE
        }else{
        signinBtn.visibility= View.GONE
            signUpBtn.visibility= View.GONE
            logoutBtn.visibility= View.GONE
            usernameTxt.visibility= View.GONE
            usernameTxt.text="welcome $username"

        }
//        find views
        val progressBar : ProgressBar=findViewById(R.id.progress_bar)
        val recyclerview : RecyclerView=findViewById(R.id.recycler_view)
//        api endpoint for get products
        val api ="https://kmuturi.alwaysdata.net/api/get_products"

//        use helper to fetch the products from api
        val helper= ApiHelper(applicationContext)
        helper.loadProducts(api,recyclerview,progressBar)
    }
}