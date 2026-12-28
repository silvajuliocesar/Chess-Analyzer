package com.example.chessanalyzer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ChessAnalyzerApp() }
    }
}

@Composable
fun ChessAnalyzerApp() {
    val pieces = listOf(
        "♜","♞","♝","♛","♚","♝","♞","♜",
        "♟","♟","♟","♟","♟","♟","♟","♟",
        "","","","","","","","",
        "","","","","","","","",
        "","","","","","","","",
        "","","","","","","","",
        "♙","♙","♙","♙","♙","♙","♙","♙",
        "♖","♘","♗","♕","♔","♗","♘","♖"
    )

    var message by remember { mutableStateOf("Ready to analyze") }

    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize().background(Color(0xFF202B36))
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("CHESS ANALYZER", color = Color.White, fontSize = 25.sp)
            Spacer(Modifier.height(20.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(8),
                modifier = Modifier.fillMaxWidth().aspectRatio(1f)
            ) {
                items(64) { index ->
                    val row = index / 8
                    val col = index % 8
                    Box(
                        modifier = Modifier.aspectRatio(1f).background(
                            if ((row + col) % 2 == 0)
                                Color(0xFFF0D9B5) else Color(0xFF779556)
                        ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(pieces[index], fontSize = 30.sp,
                            color = Color.Black)
                    }
                }
            }

            Spacer(Modifier.height(22.dp))
            Text(message, color = Color.White)
            Spacer(Modifier.height(12.dp))

            Button(onClick = {
                message = "Stockfish engine integration is next!"
            }) {
                Text("Analyze position")
            }
        }
    }
}
