package com.example.nallanudieducation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nallanudieducation.ui.ChatScreen
import com.example.nallanudieducation.ui.FavoritesScreen
import com.example.nallanudieducation.ui.LoginScreen
import com.example.nallanudieducation.ui.MainScreen
import com.example.nallanudieducation.ui.SettingsScreen
import com.example.nallanudieducation.ui.UserViewModel
import com.example.nallanudieducation.ui.theme.NALLANUDIEDUCATIONTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val userViewModel: UserViewModel = viewModel()
            val isLoggedIn by userViewModel.isLoggedIn.collectAsState()
            val darkMode by userViewModel.darkModeFlow.collectAsState(initial = false)
            val language by userViewModel.languageFlow.collectAsState(initial = "English")
            
            NALLANUDIEDUCATIONTheme(darkTheme = darkMode) {
                val navController = rememberNavController()
                
                NavHost(
                    navController = navController,
                    startDestination = if (isLoggedIn) "dashboard" else "login"
                ) {
                    composable("login") {
                        LoginScreen(onLoginSuccess = {
                            userViewModel.setLoggedIn(true)
                            navController.navigate("dashboard") {
                                popUpTo("login") { inclusive = true }
                            }
                        })
                    }
                    composable("dashboard") {
                        MainScreen(
                            onSettingsClick = { navController.navigate("settings") },
                            onFavoritesClick = { navController.navigate("favorites") },
                            onAIChatClick = { navController.navigate("ai_chat") }
                        )
                    }
                    composable("ai_chat") {
                        ChatScreen(onBack = { navController.popBackStack() })
                    }
                    composable("favorites") {
                        FavoritesScreen(onBack = { navController.popBackStack() })
                    }
                    composable("settings") {
                        SettingsScreen(
                            isDarkMode = darkMode,
                            onDarkModeToggle = { userViewModel.setDarkMode(it) },
                            currentLanguage = language,
                            onLanguageChange = { userViewModel.setLanguage(it) },
                            onLogout = {
                                userViewModel.setLoggedIn(false)
                                navController.navigate("login") {
                                    popUpTo("dashboard") { inclusive = true }
                                }
                            },
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
