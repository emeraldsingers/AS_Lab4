package com.example.lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab4.ui.theme.Lab4Theme

class SectionActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val section = intent.getIntExtra("section", 0)
        setContent {
            Lab4Theme {
                SectionScreen(section) { finish() }
            }
        }
    }
}

@Composable
fun SectionScreen(section: Int, onBack: () -> Unit) {
    var title = ""
    var texts = listOf<String>()
    var images = listOf<Int>()
    var captions = listOf<String>()
    var emojis = listOf<String>()

    if (section == 0) {
        title = stringResource(R.string.section_images)
        images = listOf(R.drawable.image1, R.drawable.image2, R.drawable.image3)
        captions = listOf(stringResource(R.string.image1), stringResource(R.string.image2), stringResource(R.string.image3))
    } else if (section == 1) {
        title = stringResource(R.string.section_jokes)
        texts = listOf(stringResource(R.string.joke1), stringResource(R.string.joke2), stringResource(R.string.joke3))
    } else if (section == 2) {
        title = stringResource(R.string.section_signs)
        texts = listOf(stringResource(R.string.sign1), stringResource(R.string.sign2), stringResource(R.string.sign3))
    } else if (section == 3) {
        title = stringResource(R.string.section_quotes)
        texts = listOf(stringResource(R.string.quote1), stringResource(R.string.quote2), stringResource(R.string.quote3))
    } else if (section == 4) {
        title = stringResource(R.string.section_sea)
        images = listOf(R.drawable.sea1, R.drawable.sea2, R.drawable.sea3)
        captions = listOf(stringResource(R.string.sea1), stringResource(R.string.sea2), stringResource(R.string.sea3))
    } else {
        title = stringResource(R.string.section_emotions)
        emojis = listOf("😀", "😢", "😡")
        captions = listOf(stringResource(R.string.emotion1), stringResource(R.string.emotion2), stringResource(R.string.emotion3))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.screen_bg))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Spacer(Modifier.height(24.dp))
        Text(
            text = title,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.accent)
        )
        Spacer(Modifier.height(16.dp))

        for (text in texts) {
            Text(
                text = text,
                fontSize = 18.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(colorResource(R.color.card_bg))
                    .padding(16.dp)
            )
            Spacer(Modifier.height(12.dp))
        }

        for (i in images.indices) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(colorResource(R.color.card_bg))
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(images[i]),
                    contentDescription = captions[i],
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp))
                )
                Spacer(Modifier.height(8.dp))
                Text(text = captions[i], fontSize = 16.sp)
            }
            Spacer(Modifier.height(12.dp))
        }

        for (i in emojis.indices) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(colorResource(R.color.card_bg))
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = emojis[i], fontSize = 64.sp, textAlign = TextAlign.Center)
                Text(text = captions[i], fontSize = 16.sp)
            }
            Spacer(Modifier.height(12.dp))
        }

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.accent))
        ) {
            Text(stringResource(R.string.back))
        }
        Spacer(Modifier.height(24.dp))
    }
}
