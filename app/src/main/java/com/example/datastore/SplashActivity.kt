package com.example.datastore

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {
    lateinit var dataStore: MyDataStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        dataStore = MyDataStore(this@SplashActivity)

        lifecycleScope.launch {
            val isLogIn = dataStore.isLogIn.first()
            val className = if (isLogIn) HomeActivity::class.java else LoginActivity::class.java

            delay(3000L)

            startActivity(Intent(this@SplashActivity,className))
            finish()

        }

    }
}