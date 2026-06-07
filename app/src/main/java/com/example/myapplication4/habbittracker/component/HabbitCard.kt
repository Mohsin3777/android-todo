package com.example.myapplication4.habbittracker.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.habittracker.model.HabitModel

@Composable
fun HabitCard(
    habit: HabitModel,
    onToggleComplete:() ->Unit,
    modifier: Modifier= Modifier
){

    val cardColor =try{
        Color(android.graphics.Color.parseColor(habit.colorHex)).copy(
            alpha = 0.15f
        )
    }catch (e : Exception){
    }



    val borderColor = try {
        Color(android.graphics.Color.parseColor(habit.colorHex)).copy(alpha = 0.3f)
    } catch (e: Exception) {
//        GlassmorphismWhite
    }
    Card(
        modifier= Modifier.fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(20.dp),
//        colors = CardDefaults.cardColors(containerColor = cardColor)
    )
    {
        Box(
        modifier= Modifier.fillMaxWidth().border(
            width = 1.dp,
            brush = Brush.linearGradient(
                colors = listOf(borderColor,Color.Yellow) as List<Color>
            ),
            shape = RoundedCornerShape(20.dp)
        )   .padding(20.dp),


        ){
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween            ){
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = habit.iconEmoji,
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = habit.title,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            text = habit.description,
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Text(
                            text = "🔥 ${habit.streakDays} day streak",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
Spacer(
    modifier= Modifier.fillMaxWidth()
)
                Checkbox(
                    checked = habit.completedToday,
                    onCheckedChange = {onToggleComplete()},
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFF4ADE80),
                        uncheckedColor = Color.Gray

                    )

                )

                Spacer(modifier = Modifier.width(16.dp))

            }


        }
    }
}



@Preview(showBackground = true)
@Composable
fun HabitCardPreview() {

HabitCard(
        habit = HabitModel(
            id = 0,
            title = "Forst",
            description = "Descriptiopn",
            colorHex = "#FF5722",
            iconEmoji = "💪",
            streakDays = 4,
            completedToday = true,
            weeklyProgress = listOf(true, false, true, true)
        ),
        onToggleComplete = {}
    )
}