
package com.akstudio.editor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
            AKStudioApp()
        }
    }
}

@Composable
fun AKStudioApp() {
    var page by remember { mutableStateOf("home") }
    var videoType by remember { mutableStateOf("Shorts") }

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
            if (page == "home") {
                Spacer(Modifier.height(25.dp))

                Text(
                    "AK AI STUDIO",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Create Amazing Videos With AI",
                    color = purple
                )

                Spacer(Modifier.height(30.dp))

                Text(
                    "अपना वीडियो बनाना शुरू करें",
                    color = Color.White,
                    fontSize = 20.sp
                )

                Spacer(Modifier.height(20.dp))

                StudioButton("🎬 Create Shorts (9:16)", purple) {
                    videoType = "Shorts"
                    page = "editor"
                }

                StudioButton("📺 Create Long Video (16:9)", purple) {
                    videoType = "Long Video"
                    page = "editor"
                }

                StudioButton("🤖 AI Video Maker", purple) {
                    page = "AI Video Maker"
                }

                StudioButton("🎙️ AI Voiceover", purple) {
                    page = "AI Voiceover"
                }

                StudioButton("✍️ Auto Captions", purple) {
                    page = "Auto Captions"
                }

                StudioButton("🎵 Music & Audio", purple) {
                    page = "Music & Audio"
                }

                Spacer(Modifier.weight(1f))

                Text(
                    "Made with ❤️ AK AI Studio",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = { page = "home" }) {
                        Text("← Back", color = purple)
                    }
                }

                Spacer(Modifier.height(25.dp))

                Text(
                    if (page == "editor") "$videoType Editor" else page,
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(25.dp))

                if (page == "editor") {
                    Text(
                        if (videoType == "Shorts")
                            "9:16 Vertical Video"
                        else
                            "16:9 Landscape Video",
                        color = purple,
                        fontSize = 17.sp
                    )

                    Spacer(Modifier.height(30.dp))

                    Text(
                        "Your Editing Workspace",
                        color = Color.White,
                        fontSize = 20.sp
                    )

                    Spacer(Modifier.height(25.dp))

                    StudioButton("📁 Import Video / Photo", purple) {}
                    StudioButton("✂️ Trim / Cut Video", purple) {}
                    StudioButton("🎵 Add Music", purple) {}
                    StudioButton("✍️ Add Text", purple) {}
                    StudioButton("🎙️ Add Voiceover", purple) {}
                    StudioButton("💾 Export Video", purple) {}

                    Spacer(Modifier.height(15.dp))

                    Text(
                        "Editing tools will be added in the next update.",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                } else {
                    Text(
                        "यह फीचर अगले अपडेट में जोड़ा जाएगा।",
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }
}

@Composable
fun StudioButton(
    label: String,
    color: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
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

    
