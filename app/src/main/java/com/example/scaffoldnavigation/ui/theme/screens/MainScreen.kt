package com.example.scaffoldnavigation.ui.theme.screens

import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.scaffoldnavigation.ui.theme.components.MainTopAppBar
import com.example.scaffoldnavigation.ui.theme.components.ScreenTopBar
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding

@Composable
fun MainScreen(navController: NavController) {
    Scaffold(
        topBar = { MainTopAppBar("My app", navController) },
    ) { innerPadding ->
        Text(text="Home Screen",modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun InfoScreen(navController: NavController) {
    Scaffold(
        topBar = { ScreenTopBar("Info", navController) },
    ) { innerPadding ->
        Text(text="Info Screen",modifier = Modifier.padding(innerPadding))
    }
}

@Composable
fun SettingsScreen(navController: NavController) {
    Scaffold(
        topBar = { ScreenTopBar("Settings", navController) },
    ) { innerPadding ->
        Text(text="Settings Screen",modifier = Modifier.padding(innerPadding))
    }
}