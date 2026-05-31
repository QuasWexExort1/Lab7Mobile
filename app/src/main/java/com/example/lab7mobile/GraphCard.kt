package com.example.lab7mobile

import androidx.benchmark.traceprocessor.Row
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp


@Composable
fun GraphCard() {

    Card(
        modifier = Modifier
            .width(340.dp)
            .height(700.dp),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF7F7F7)
        )
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(24.dp)
            ) {



                Spacer(modifier = Modifier.height(30.dp))

                ChartModeSelector()

                Spacer(modifier = Modifier.height(30.dp))

                CountrySelector()

                Spacer(modifier = Modifier.height(20.dp))

                CovidGraph()
            }

            BottomPanel()
        }
    }
}

@Composable
fun BottomPanel() {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp),
        shape = RoundedCornerShape(
            topStart = 40.dp,
            topEnd = 40.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1F1F23)
        )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "SYMPTOMS",
                    color = Color.White
                )

                Spacer(modifier = Modifier.width(10.dp))

                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .background(
                            Color(0xFFFF0D57),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "i",
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            OutlinedButton(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                border = BorderStroke(
                    1.dp,
                    Color(0xFFFF0D57)
                )
            ) {
                Text(
                    "See more graphs",
                    color = Color(0xFFFF0D57)
                )
            }
        }
    }
}

@Composable
fun ChartModeSelector() {

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.Black
            )
        ) {
            Text(
                "LINEAR",
                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 8.dp
                ),
                color = Color.White
            )
        }

        Text(
            "LOGARITHMIC",
            color = Color.Gray
        )
    }
}

@Composable
fun CountrySelector() {

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "GLOBAL",
            color = Color(0xFFFF0D57),
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.width(20.dp))

        Text(
            text = "RUSSIA",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.weight(1f))

        FloatingActionButton(
            onClick = {},
            containerColor = Color.White
        ) {
            Text(
                "↻",
                color = Color(0xFFFF0D57)
            )
        }
    }
}

@Composable
fun CovidGraph() {

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(320.dp)
    ) {

        val path = Path()

        path.moveTo(0f, size.height)

        path.cubicTo(
            100f, 450f,
            200f, 400f,
            300f, 300f
        )

        path.cubicTo(
            400f, 250f,
            500f, 150f,
            size.width, 50f
        )

        drawPath(
            path = path,
            color = Color(0xFFFF0D57),
            style = Stroke(
                width = 8f,
                cap = StrokeCap.Round
            )
        )
    }
}