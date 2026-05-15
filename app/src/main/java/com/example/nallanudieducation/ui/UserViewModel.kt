package com.example.nallanudieducation.ui

import android.app.Application
import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

private val Context.dataStore by preferencesDataStore(name = "settings")

class UserViewModel(application: Application) : AndroidViewModel(application) {
    
    private val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
    private val DARK_MODE = booleanPreferencesKey("dark_mode")
    private val LANGUAGE = stringPreferencesKey("language")

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn = _isLoggedIn.asStateFlow()

    val darkModeFlow: Flow<Boolean> = application.dataStore.data.map { it[DARK_MODE] ?: false }
    val languageFlow: Flow<String> = application.dataStore.data.map { it[LANGUAGE] ?: "English" }
    
    init {
        viewModelScope.launch {
            application.dataStore.data.collect { prefs ->
                _isLoggedIn.value = prefs[IS_LOGGED_IN] ?: false
            }
        }
    }

    fun setLoggedIn(loggedIn: Boolean) {
        viewModelScope.launch {
            getApplication<Application>().dataStore.edit { it[IS_LOGGED_IN] = loggedIn }
            _isLoggedIn.value = loggedIn
        }
    }

    fun setDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            getApplication<Application>().dataStore.edit { it[DARK_MODE] = enabled }
        }
    }

    fun setLanguage(language: String) {
        viewModelScope.launch {
            getApplication<Application>().dataStore.edit { it[LANGUAGE] = language }
        }
    }
}
