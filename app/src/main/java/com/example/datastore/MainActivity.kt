package com.example.datastore

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.ads.mediationtestsuite.activities.HomeActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    lateinit var dataStore: MyDataStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dataStore = MyDataStore(this@MainActivity)

        lifecycleScope.launch {
            val isLogIn = dataStore.isLogIn.first()
            val className = if (isLogIn) HomeActivity::class.java else Login::class.java

            delay(3000L)

            startActivity(Intent(this@MainActivity,className))
            finish()

        }

    }
}