package com.example.datastore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import kotlin.jvm.java

class HomeActivity : AppCompatActivity() {
    lateinit var btLogout : Button
    lateinit var dataStore: MyDataStore
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        btLogout = findViewById(R.id.btLogout)
        dataStore = MyDataStore(this@HomeActivity)

        btLogout.setOnClickListener {
            navigateLogin()
        }

    }

    fun navigateLogin() = lifecycleScope.launch {
        dataStore.setIsLogIn(false)
        startActivity(Intent(this@HomeActivity, LoginActivity::class.java))
        finish()

    }
}