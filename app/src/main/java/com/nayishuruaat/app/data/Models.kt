package com.nayishuruaat.app.data

import androidx.compose.ui.graphics.Color

data class Milestone(
    val title: String,
    val note: String,
    val done: Boolean = false
)

data class Journey(
    val id: Int,
    val title: String,
    val subtitle: String,
    val emoji: String,
    val streak: Int,
    val totalDays: Int,
    val gradientStart: Color,
    val gradientEnd: Color,
    val milestones: List<Milestone>
) {
    val doneCount: Int get() = milestones.count { it.done }
    val progress: Float get() = if (milestones.isEmpty()) 0f else doneCount.toFloat() / milestones.size
    val nextMilestone: Milestone? get() = milestones.firstOrNull { !it.done }
}

data class DailyTask(
    val id: Int,
    val title: String,
    val meta: String,
    val emoji: String,
    val done: Boolean = false
)

data class Challenge(
    val id: Int,
    val title: String,
    val tag: String,
    val days: Int,
    val emoji: String,
    val gradientStart: Color,
    val gradientEnd: Color
)

data class WeekDay(
    val letter: String,
    val day: Int,
    val isToday: Boolean,
    val completed: Boolean
)
