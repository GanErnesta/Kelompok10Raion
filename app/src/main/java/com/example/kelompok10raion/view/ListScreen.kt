package com.example.kelompok10raion.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.kelompok10raion.data.Song

@Composable
fun SongItem(song: Song, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable{onClick()}
            .background(color = Color.White),
        shape = RoundedCornerShape(12.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = Color(0xFFF8F8F8)
        ),
        elevation = androidx.compose.material3.CardDefaults.cardElevation(
            defaultElevation = 5.dp
        )
    ) {
        Row(
            modifier = Modifier
                .background(Color(0xFFF8F8F8))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = song.image),
                contentDescription = null,
                modifier = Modifier
                    .size(50.dp)
                    .padding(end = 12.dp),
                contentScale = ContentScale.Crop
            )

            Column {
                Text(text = song.title, color = Color.Black)
                Text(text = song.artist, color = Color.DarkGray)
            }
        }
    }
}
