package com.example.sokogardenapp_peter

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val signInButton = findViewById<Button>(R.id.signin)

//        making sign in request to verify user

        signInButton.setOnClickListener {
//            getting user details

            val data = RequestParams()
            data.put("email",email.text.toString())
            data.put("password",password.text.toString())
//            making the actual request
            val api_url = "https://moseshyrax.alwaysdata.net/api/signin"

            val helper = ApiHelper(applicationContext)
            helper.post_login(api_url,data)
        }

        val signupActivityCall = findViewById<Button>(R.id.signup)
        signupActivityCall.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
    }
}