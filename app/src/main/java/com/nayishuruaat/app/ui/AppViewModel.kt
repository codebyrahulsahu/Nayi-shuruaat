package com.nayishuruaat.app.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.nayishuruaat.app.data.Challenge
import com.nayishuruaat.app.data.DailyTask
import com.nayishuruaat.app.data.Journey
import com.nayishuruaat.app.data.MockData

/**
 * Single source of truth for the UI-only build.
 * Everything is held in memory; add DataStore/Room here later.
 */
class AppViewModel : ViewModel() {

    var onboardingDone by mutableStateOf(false)
        private set

    var darkTheme by mutableStateOf(false)
        private set

    var remindersOn by mutableStateOf(true)
        private set

    var journeys by mutableStateOf(MockData.journeys)
        private set

    var tasks by mutableStateOf(MockData.todayTasks)
        private set

    val streak: Int get() = MockData.streakDays
    val tasksDone: Int get() = tasks.count { it.done }
    val tasksTotal: Int get() = tasks.size
    val journeysDone: Int get() = journeys.count { it.progress >= 1f }

    fun finishOnboarding() {
        onboardingDone = true
    }

    fun toggleTheme() {
        darkTheme = !darkTheme
    }

    fun toggleReminders() {
        remindersOn = !remindersOn
    }

    fun toggleTask(id: Int) {
        tasks = tasks.map { if (it.id == id) it.copy(done = !it.done) else it }
    }

    fun journeyById(id: Int): Journey? = journeys.firstOrNull { it.id == id }

    fun toggleMilestone(journeyId: Int, index: Int) {
        journeys = journeys.map { journey ->
            if (journey.id != journeyId) {
                journey
            } else {
                journey.copy(
                    milestones = journey.milestones.mapIndexed { i, milestone ->
                        if (i == index) milestone.copy(done = !milestone.done) else milestone
                    }
                )
            }
        }
    }

    fun startChallenge(challenge: Challenge): Boolean {
        val alreadyThere = journeys.any { it.title == challenge.title }
        if (!alreadyThere) {
            journeys = journeys + MockData.journeyFrom(challenge)
        }
        return !alreadyThere
    }
}
