package com.example.lab4

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab4.ui.theme.Lab4Theme

class MenuActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab4Theme {
                MenuScreen()
            }
        }
    }
}

@Composable
fun MenuScreen() {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.screen_bg))
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.main_title),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.accent)
        )
        Spacer(Modifier.height(24.dp))
        for (i in 0..5) {
            var title = ""
            if (i == 0) {
                title = stringResource(R.string.section_images)
            } else if (i == 1) {
                title = stringResource(R.string.section_jokes)
            } else if (i == 2) {
                title = stringResource(R.string.section_signs)
            } else if (i == 3) {
                title = stringResource(R.string.section_quotes)
            } else if (i == 4) {
                title = stringResource(R.string.section_sea)
            } else {
                title = stringResource(R.string.section_emotions)
            }
            MenuButton(title) {
                val intent = Intent(context, SectionActivity::class.java)
                intent.putExtra("section", i)
                context.startActivity(intent)
            }
        }
        MenuButton(stringResource(R.string.section_about)) {
            context.startActivity(Intent(context, AboutActivity::class.java))
        }
    }
}

@Composable
fun MenuButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.accent))
    ) {
        Text(text = text, fontSize = 18.sp, modifier = Modifier.padding(8.dp))
    }
    Spacer(Modifier.height(12.dp))
}
