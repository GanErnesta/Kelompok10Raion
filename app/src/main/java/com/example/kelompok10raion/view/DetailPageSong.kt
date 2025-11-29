package com.example.kelompok10raion.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.kelompok10raion.data.SongData

@Composable
fun SongDetailPage(id: Int, navController: NavController) {

    val song = SongData.getSongById(id)
    if (song == null) {
        Text("Lagu tidak ditemukan")
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        IconButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier.size(40.dp)
        ) {
            Icon(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {

            Image(
                painter = painterResource(id = song.image),
                contentDescription = null,
                modifier = Modifier.size(220.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(song.title, color = Color.Black)
            Text(song.artist, color = Color.DarkGray)
            Text(song.description, color = Color.Gray)

            Spacer(modifier = Modifier.height(20.dp))

            Text("Genre : ${song.genre}", color = Color.DarkGray)
            Text("Durasi : ${song.duration}", color = Color.DarkGray)

        }
    }
}
