package com.example.shazy_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.service.autofill.UserData
import android.widget.Button
import android.widget.EditText
import android.widget.TextSwitcher
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.resources.TextAppearance
import com.loopj.android.http.RequestParams

class SigninActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signin)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        code comes here
//        variables for all the views
        val emailEditText : EditText=findViewById(R.id.email)
        val passwordEditText : EditText=findViewById(R.id.Password)
        val loginBtn : Button=findViewById(R.id.login_btn)
        val signupTxt : TextView=findViewById(R.id.Sign_txt)
//       intent to open signup activity
        signupTxt.setOnClickListener {
            startActivity(Intent(applicationContext, SignupActivity::class.java))
        }
//    handle login
        loginBtn.setOnClickListener {
//            create userdata
            val userData= RequestParams()
//            retrive the values ie email and password from the views
            val email =emailEditText.text.toString()
            val password=passwordEditText.text.toString()

        if (email!=""&& password!=""){
//            add email and password to userdata variables

            userData.put("password",password)
            userData.put("email",email)
//  Api signin endpoint
            val api="https://kmuturi.alwaysdata.net/api/signin"
//send user data
            val helper= ApiHelper(applicationContext)
            helper.post_login(api,userData)

        }else{
            Toast.makeText(
                applicationContext,
                "please fill out the form completely",
                Toast.LENGTH_SHORT
            ).show()
        }

        }
    }
}