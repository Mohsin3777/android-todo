// model/Habit.kt
package com.example.habittracker.model

data class HabitModel(
    val id: Int,
    val title: String,
    val description: String,
    val colorHex: String,      // e.g., "#FF6B6B"
    val iconEmoji: String,      // e.g., "💧"
    val streakDays: Int,
    val completedToday: Boolean,
    val weeklyProgress: List<Boolean> // 7 days, true = done
)