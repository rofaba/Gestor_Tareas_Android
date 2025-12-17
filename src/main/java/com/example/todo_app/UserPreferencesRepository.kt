package com.example.todo_app

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

class UserPreferencesRepository(context: Context) {

    private val dataStore = context.dataStore

    private object PreferencesKeys {
        val USER_EMAIL = stringPreferencesKey("user_email")
        val USER_PASSWORD = stringPreferencesKey("user_password")
    }

    suspend fun saveUserCredentials(email: String, password: String) {
        dataStore.edit {
            it[PreferencesKeys.USER_EMAIL] = email
            it[PreferencesKeys.USER_PASSWORD] = password
        }
    }

    val userEmail: Flow<String?> = dataStore.data.map {
        it[PreferencesKeys.USER_EMAIL]
    }

    val userPassword: Flow<String?> = dataStore.data.map {
        it[PreferencesKeys.USER_PASSWORD]
    }

}