package com.example.kelompok10raion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kelompok10raion.ui.theme.Pasifico

@Composable
fun HomePage(navController: NavController){
    var mood by remember { mutableStateOf("") }
    val backgroundColor = when (mood) {
        "happy" -> Color(0xFFB8DAF7)
        "sad" -> Color(0xFFFF9292)
        else -> Color(0xFFC8AFD5)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Moodsic",
            fontSize = 38.sp,
            fontFamily = Pasifico,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.padding(top = 60.dp))
        Text("Haii selamat datang di mood kamu!!!")
        Text("Pilih mood kamu sekarang🎧")
        Spacer(modifier = Modifier.padding(10.dp))

        Button(
            modifier = Modifier
                .width(300.dp)
                .height(35.dp)
                .then(if (mood == "happy")
                    Modifier.shadow(5.dp, RoundedCornerShape(20.dp))
                else Modifier),
            onClick = { mood = "happy" },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB8DAF7))
        ) {
            Text("Happy 😜", color = Color.Black)
        }
        Spacer(modifier = Modifier.height(10.dp))

        Button(
            modifier = Modifier
                .width(300.dp)
                .height(35.dp)
                .then(if (mood =="sad")
                    Modifier.shadow(5.dp, RoundedCornerShape(20.dp))
                else Modifier),
            onClick = { mood = "sad" },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9292))
        ) {
            Text("Sad 😰", color = Color.Black)
        }

        Spacer(modifier = Modifier.padding(20.dp))

        Text("Mood kamu saat ini: $mood🎶")

        Button(
            modifier = Modifier
                .fillMaxWidth(),
            enabled = mood.isNotEmpty(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.DarkGray,
                disabledContainerColor = Color.LightGray,
                contentColor = Color.White,
                disabledContentColor = Color.Black
            ),
            onClick = {
                if (mood == "happy") {
                    navController.navigate("happy_song")
                } else if (mood == "sad") {
                    navController.navigate("sad_song")
                }
            }
        ) {
            Text("Masuk ke lagu $mood")
        }
    }
}
