package com.example.datastore

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlin.jvm.java

class Login : AppCompatActivity() {
    lateinit var btLogin : Button
    lateinit var dataStore: MyDataStore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        btLogin = findViewById(R.id.btLogin)
        dataStore = MyDataStore(this@Login)

        btLogin.setOnClickListener {
            navigateLogout()
        }

    }

    fun navigateLogout() = lifecycleScope.launch {
        dataStore.setIsLogIn(true)
        startActivity(Intent(this@Login, Logout::class.java))
        finish()
    }
}