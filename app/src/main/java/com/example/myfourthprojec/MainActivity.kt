package com.example.myfourthprojec

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfourthprojec.ui.theme.MyFourthProjecTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFourthProjecTheme {
                BusinessCardScreen()
            }
        }
    }
    @Composable
    fun BusinessCardScreen() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFD6E8D6)), // light greenish background
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo
            val image = painterResource(R.drawable.android_logo)
            Image(painter = image, contentDescription = null, // <-- add an image to res/drawable contentDescription = "Android Logo",
                modifier = Modifier
                    .size(120.dp)
                    .padding(bottom = 2.dp)
            )

            // Name
            Text(
                text = "Jennifer Doe",
                fontSize = 32.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black
            )

            // Title
            Text(
                text = "Android Developer Extraordinaire",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF2A7A2A),
                modifier = Modifier.padding( bottom = 100.dp)
            )

            // Contact Section
            Column(
                horizontalAlignment = Alignment.Start,
                modifier = Modifier.padding(top = 16.dp)
            ) {
                ContactRow(icon = Icons.Default.Phone, text = "+11 (123) 444 555 666")
                ContactRow(icon = Icons.Default.Share, text = "@AndroidDev")
                ContactRow(icon = Icons.Default.Email, text = "jen.doe@android.com")
            }
        }
    }

    @Composable
    fun ContactRow(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 6.dp)
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = Color(0xFF2A7A2A),
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(text, fontSize = 16.sp)
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun PreviewBusinessCard() {
        BusinessCardScreen()
    }
}