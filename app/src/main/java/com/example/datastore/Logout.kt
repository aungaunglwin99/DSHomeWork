package com.example.datastore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlin.jvm.java

class Logout : AppCompatActivity() {
    lateinit var btLogout : Button
    lateinit var dataStore: MyDataStore
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_logout)

        btLogout = findViewById(R.id.btLogout)
        dataStore = MyDataStore(this@Logout)

        btLogout.setOnClickListener {
            navigateLogout()
        }

    }

    fun navigateLogout() = lifecycleScope.launch {
        dataStore.setIsLogIn(false)
        startActivity(Intent(this@Logout, MainActivity::class.java))
        finish()

    }
}