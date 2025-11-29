package com.example.kelompok10raion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kelompok10raion.ui.theme.Kelompok10RaionTheme
import com.example.kelompok10raion.view.HappyScreen
import com.example.kelompok10raion.view.SadScreen
import com.example.kelompok10raion.view.SongDetailPage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Kelompok10RaionTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) {innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("home"){
                            HomePage(navController)
                        }
                        composable("happy_song"){
                            HappyScreen(navController)
                        }
                        composable("sad_song"){
                            SadScreen(navController)
                        }
                        composable("song_detail/{id}") { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("id")?.toInt() ?: 0
                            SongDetailPage(id = id, navController = navController)
                        }
                    }
                }
            }
        }
    }
}
