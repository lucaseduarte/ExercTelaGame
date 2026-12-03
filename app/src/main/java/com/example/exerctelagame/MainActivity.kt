package com.example.exerctelagame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.exerctelagame.ui.theme.ExercTelaGameTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.sp
import com.example.exerctelagame.ui.theme.PixelFont

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ExercTelaGameTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GameScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun GameScreen(modifier: Modifier = Modifier) {

    var gameOver by remember { mutableStateOf(false) }

    if (gameOver) {

        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {

                val colors = listOf(
                    Color.Green,
                    Color.Red,
                    Color.Blue,
                    Color.Yellow,
                    Color.Green
                )

                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    colors.forEach { color ->

                        AndroidEnemy(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f),
                            color = color
                        )
                    }
                }

                Text(
                    text = "GAME OVER",
                    fontSize = 67.67.sp,
                    color = Color.White,
                    fontFamily = PixelFont
                )
            }
        }

    } else {

        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {

            GameHeader()

            GameMain(
                modifier = Modifier
                    .padding(top = 10.dp)
                    .padding(bottom = 325.dp)
            )

            GameFooter(
                onStartClick = {
                    gameOver = true
                }
            )
        }
    }
}
@Composable
fun GameHeader(modifier: Modifier = Modifier) {

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "SCORE: 0050",
            color = Color.White,
            fontFamily = PixelFont

        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "LIVES:",
                color = Color.White,
                fontFamily = PixelFont
            )

            repeat(3){
                AndroidEnemy(
                    modifier = Modifier
                        .size(40.dp)
                        .padding(1.dp),
                    color = Color.Green
                )
            }
        }
    }
}

@Composable
fun GameMain(modifier: Modifier = Modifier) {

    val colors = listOf(
        Color.Green,
        Color.Red,
        Color.Blue,
        Color.Yellow,
        Color.Green
    )

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        colors.forEach { color ->

            AndroidEnemy(
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f),
                color = color
            )

        }
    }
}

@Composable
fun GameFooter(
    modifier: Modifier = Modifier,
    onStartClick: () -> Unit
) {

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            modifier = Modifier.size(100.dp),
            painter = painterResource(R.drawable.img),
            contentDescription = "Img"
        )

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            onClick = {
                onStartClick()
            }
        ) {
            Text("PRESS START")
        }
    }
}

@Composable
fun AndroidEnemy(
    color: Color,
    modifier: Modifier = Modifier
) {
    Image(
        modifier = modifier,
        painter  = painterResource(R.drawable.ic_launcher_foreground),
        colorFilter = ColorFilter.tint(color = color),
        contentDescription = "Android Enemy"
    )

}

@Preview(showBackground = true)
@Composable
fun GameScreenPreview() {
    ExercTelaGameTheme {
        GameScreen()
    }
}