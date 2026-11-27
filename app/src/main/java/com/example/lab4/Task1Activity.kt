package com.example.lab4

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import com.example.lab4.ui.theme.Lab4Theme

class Task1Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab4Theme {
                Task1Screen()
            }
        }
    }
}

@Composable
fun Task1Screen() {
    Column(
        modifier = Modifier.fillMaxSize().background(colorResource(R.color.white)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(modifier = Modifier.width(IntrinsicSize.Max)) {
            MenuItem(stringResource(R.string.menu_new_game))
            MenuItem(stringResource(R.string.menu_continue))
            MenuItem(stringResource(R.string.menu_options))
            MenuItem(stringResource(R.string.menu_about))
        }
    }
}

@Composable
fun menuStyle(): TextStyle {
    return TextStyle(
        fontSize = dimensionResource(R.dimen.menu_text_size).value.sp,
        fontWeight = FontWeight.Bold,
        color = colorResource(R.color.white),
        textAlign = TextAlign.Center
    )
}

@Composable
fun MenuItem(text: String) {
    val context = LocalContext.current
    val message = stringResource(R.string.menu_clicked, text)
    Text(
        text = text,
        style = menuStyle(),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { Toast.makeText(context, message, Toast.LENGTH_SHORT).show() }
            .background(colorResource(R.color.black))
            .padding(dimensionResource(R.dimen.menu_padding))
    )
    Spacer(Modifier.height(dimensionResource(R.dimen.menu_margin_bottom)))
}
