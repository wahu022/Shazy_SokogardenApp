package com.example.shazy_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        code comes here
//        variables
        val usernameEditText: EditText = findViewById(R.id.Username)
        val emailEditText: EditText = findViewById(R.id.email)
        val passwordEditText: EditText = findViewById(R.id.password)
        val phoneEditText: EditText = findViewById(R.id.phone)
        val signinTxt: TextView = findViewById(R.id.sign_in)
        val signupBtn: Button = findViewById(R.id.sign_up)
//        intent to go sign in activity
        signinTxt.setOnClickListener {
            val intent = Intent(applicationContext, SigninActivity::class.java)
            startActivity(intent)

//            handle signup
            signupBtn.setOnClickListener {
                val userData = RequestParams()


                val username = usernameEditText.text.toString()
                val email = emailEditText.text.toString()
                val phone = phoneEditText.text.toString()
                val password = passwordEditText.text.toString()
                if (username != "" && email != "" && phone != "" && password != "") {
//                retrieve data from views
                    userData.put("username", username)
                    userData.put("email", email)
                    userData.put("phone", phone)
                    userData.put("password", password)

//                api signup
                    val api = "https://kmuturi.alwaysdata.net?api/signup"
//                get the api helper to send data
                    val helper = ApiHelper(applicationContext)
                    helper.post(api, userData)

                } else {
                    Toast.makeText(
                        applicationContext,
                        "please fill out the form completely",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}