package com.example.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MyDataStore(private val context : Context) {

    companion object{
        private const val DATASTORE_NAME = "my_pref"

        val Context.dataStore : DataStore<Preferences> by preferencesDataStore(
            name = "DATASTORE_NAME"
        )
    }

    object AppPreferences{
        val IS_LOG_IN = booleanPreferencesKey("is_log_in")
    }

    suspend fun setIsLogIn(isLogIn : Boolean){
        context.dataStore.edit { prefs ->
            prefs[AppPreferences.IS_LOG_IN] = isLogIn
        }
    }

    val isLogIn : Flow<Boolean> =
        context.dataStore.data.map{ prefs ->
            prefs[AppPreferences.IS_LOG_IN] ?: false
        }
}