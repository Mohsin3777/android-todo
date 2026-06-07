package com.example.myapplication4.habbittracker.component

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication4.ui.theme.Pink40

@Composable
fun ProgressRing(
    progress:Float,
    modifier: Modifier=Modifier.size(120.dp)
){
    Box(
        modifier=modifier,
        contentAlignment = Alignment.Center
    ){
        Canvas(
            modifier = Modifier.matchParentSize() ){
            // Background circle

            drawArc(

                        color = Color.White.copy(alpha = 0.1f),
                startAngle = -90f,
                sweepAngle =360f,
                useCenter =false,

                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
            )


            drawArc(
                color = Pink40,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)

            )


            }

        Text(text = "${(progress *100).toInt()}%",
            color = Color.White.copy(alpha = 0.15f)

        )

    }
}

@Preview(showBackground = false)
@Composable
fun ProgressRingPreview() {
    ProgressRing(
        progress = 20.toFloat()
    )

}