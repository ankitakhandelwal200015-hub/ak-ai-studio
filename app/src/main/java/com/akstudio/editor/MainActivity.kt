
package com.akstudio.editor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AKStudioScreen()
        }
    }
}

@Composable
fun AKStudioScreen() {
    val bg = Color(0xFF101018)
    val purple = Color(0xFF9B6DFF)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(bg)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(25.dp))

            Text(
                "AK AI STUDIO",
                color = Color.White,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "Create Amazing Videos With AI",
                color = purple,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(30.dp))

            Text(
                "अपना वीडियो बनाना शुरू करें",
                color = Color.White,
                fontSize = 20.sp
            )

            Spacer(Modifier.height(20.dp))

            StudioButton("🎬  Create Shorts (9:16)", purple)
            StudioButton("📺  Create Long Video (16:9)", purple)
            StudioButton("🤖  AI Video Maker", purple)
            StudioButton("🎙️  AI Voiceover", purple)
            StudioButton("✍️  Auto Captions", purple)
            StudioButton("🎵  Music & Audio", purple)

            Spacer(Modifier.height(25.dp))

            Text(
                "Video Export",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(10.dp))

            Text(
                "1080p  |  2K  |  4K",
                color = purple,
                fontSize = 18.sp
            )

            Spacer(Modifier.weight(1f))

            Text(
                "Made with ❤️ AK AI Studio",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun StudioButton(label: String, color: Color) {
    Button(
        onClick = { },
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .height(55.dp),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color
        )
    ) {
        Text(
            label,
            color = Color.White,
            fontSize = 16.sp
        )
    }
}
