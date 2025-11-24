package com.example.datastore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlin.jvm.java

class LoginActivity : AppCompatActivity() {
    lateinit var btLogin : Button
    lateinit var dataStore: MyDataStore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        btLogin = findViewById(R.id.btLogin)
        dataStore = MyDataStore(this@LoginActivity)

        btLogin.setOnClickListener {
            navigateHome()
        }

    }

    fun navigateHome() = lifecycleScope.launch {
        dataStore.setIsLogIn(true)
        startActivity(Intent(this@LoginActivity, HomeActivity::class.java))
        finish()
    }
}