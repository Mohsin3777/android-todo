package com.example.myapplication4.habbittracker.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.habittracker.model.HabitModel
import com.example.myapplication4.habbittracker.component.EmptyState
import com.example.myapplication4.habbittracker.component.HabitCard
import com.example.myapplication4.habbittracker.component.ProgressRing

@OptIn(ExperimentalMaterial3Api::class)
@Composable()
fun HabbitTrackerList(

) {

    var habits by remember {
        mutableStateOf(
            listOf(
                HabitModel(
                    id = 1,
                    title = "Drink Water",
                    description = "8 glasses per day",
                    colorHex = "#3B82F6",
                    iconEmoji = "💧",
                    streakDays = 12,
                    completedToday = false,
                    weeklyProgress = listOf(true, true, true, false, true, true, false)
                ),

                HabitModel(
                    id = 2,
                    title = "Read Books",
                    description = "30 minutes daily",
                    colorHex = "#8B5CF6",
                    iconEmoji = "📚",
                    streakDays = 5,
                    completedToday = true,
                    weeklyProgress = listOf(true, false, true, true, true, false, true)
                ),
            )
        )
    }

    val completedCount =habits.count{it.completedToday}
    val progress = if(habits.isNotEmpty())completedCount.toFloat()/habits.size
    else 0f

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("My Habits",
                        style = MaterialTheme.typography.headlineLarge

                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Green,
                    titleContentColor = Color.White
                )
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* TODO: Add habit */ },
                containerColor = Color(0xFF8B5CF6),
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add habit")

            }
        },
        containerColor = Color.Black

    ) {

            padding ->
        LazyColumn(
            modifier = Modifier.padding(padding)

        ) {


            item {

                Column (
                    modifier = Modifier.fillMaxWidth()
                        .padding(vertical = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally

                ){
                    ProgressRing(progress=progress)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "$completedCount of ${habits.size} completed",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Blue
                    )
                }
            }

            if(habits.isEmpty()){
                item { EmptyState() }
            }else{
                items(
                    items = habits,
                    key = { it.id }
                ){ habit ->
                    HabitCard(habit=habit,
                        onToggleComplete = {
habits=habits.map { h->
    if(h.id==habit.id) h.copy(completedToday = !h.completedToday)
    else h

}
                        }
                        )
                }

            }
            item { Spacer(modifier = Modifier.height(80.dp)) }

        }
    }
}



@Preview(showBackground = false)
@Composable
fun HabbitTrackerListPreview() {
 HabbitTrackerList(
    )


}


@Composable
fun HabitTrackerApp() {
//    HabitTrackerTheme(darkTheme = true) {
//        com.example.myapplication3.habittracker.HabbitTrackerList()
//    }
    HabbitTrackerList()
}


