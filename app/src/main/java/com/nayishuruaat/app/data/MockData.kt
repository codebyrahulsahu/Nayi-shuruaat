package com.nayishuruaat.app.data

import androidx.compose.ui.graphics.Color

/**
 * Dummy data for the UI-only build. Everything here is local so the app runs
 * without a backend; swap these lists for repository/API calls later.
 */
object MockData {

    const val userName = "Aarav"
    const val streakDays = 12
    const val todayLabel = "Budhvaar, 24 December"
    const val greeting = "Subah bakhair"

    val journeys: List<Journey> = listOf(
        Journey(
            id = 1,
            title = "Roz subah 6 baje uthna",
            subtitle = "21 din ka safar · din 9",
            emoji = "🌅",
            streak = 12,
            totalDays = 21,
            gradientStart = Color(0xFFFF8A3D),
            gradientEnd = Color(0xFFE24A12),
            milestones = listOf(
                Milestone("Alarm set karein", "Raat 10:30 baje", true),
                Milestone("Pehle 7 din", "Bina snooze uthna", true),
                Milestone("Aadha safar", "11 din tak consistent", true),
                Milestone("Aakhri hafta", "17 din tak consistent", false),
                Milestone("21 din poore", "Nayi aadat ban gayi", false)
            )
        ),
        Journey(
            id = 2,
            title = "Kotlin seekhna",
            subtitle = "30 din ka safar · din 6",
            emoji = "💻",
            streak = 6,
            totalDays = 30,
            gradientStart = Color(0xFF6C63E8),
            gradientEnd = Color(0xFF2A1F6B),
            milestones = listOf(
                Milestone("Basics", "Variables, loops, functions", true),
                Milestone("OOP", "Classes aur objects", true),
                Milestone("Coroutines", "Async programming", false),
                Milestone("Mini project", "Ek chhota app banana", false)
            )
        ),
        Journey(
            id = 3,
            title = "Roz 30 minute walk",
            subtitle = "14 din ka safar · din 11",
            emoji = "🚶",
            streak = 11,
            totalDays = 14,
            gradientStart = Color(0xFF23C4A8),
            gradientEnd = Color(0xFF0B7A6B),
            milestones = listOf(
                Milestone("Shoes nikalo", "Pehla kadam", true),
                Milestone("5 din", "Consistency build karein", true),
                Milestone("10 din", "Aadha safar", true),
                Milestone("14 din", "Nayi aadat", false)
            )
        ),
        Journey(
            id = 4,
            title = "Journal likhna",
            subtitle = "10 din ka safar · din 2",
            emoji = "📖",
            streak = 2,
            totalDays = 10,
            gradientStart = Color(0xFFFF8FA3),
            gradientEnd = Color(0xFFC0392B),
            milestones = listOf(
                Milestone("Notebook ready", "Pen aur diary", true),
                Milestone("3 din", "Roz 5 line likhna", false),
                Milestone("7 din", "Ek hafta poora", false),
                Milestone("10 din", "Review karein", false)
            )
        )
    )

    val todayTasks: List<DailyTask> = listOf(
        DailyTask(
            id = 1,
            title = "20 minute padhai",
            meta = "Kotlin · Chapter 4",
            emoji = "📚",
            done = true
        ),
        DailyTask(
            id = 2,
            title = "Journal me 5 line",
            meta = "Aaj ka reflection",
            emoji = "✍️"
        ),
        DailyTask(
            id = 3,
            title = "30 minute walk",
            meta = "Shaam 6:30 baje",
            emoji = "👟"
        )
    )

    val challenges: List<Challenge> = listOf(
        Challenge(1, "7 din no sugar", "Health", 7, "🍬", Color(0xFFFFB547), Color(0xFFE24A12)),
        Challenge(2, "30 din coding", "Career", 30, "⌨️", Color(0xFF6C63E8), Color(0xFF2A1F6B)),
        Challenge(3, "21 din meditation", "Mind", 21, "🧘", Color(0xFF23C4A8), Color(0xFF0B7A6B)),
        Challenge(4, "14 din early rise", "Discipline", 14, "🌄", Color(0xFFFF8A3D), Color(0xFFC0392B)),
        Challenge(5, "10 din journal", "Mind", 10, "📓", Color(0xFFFF8FA3), Color(0xFFB0306B)),
        Challenge(6, "30 din reading", "Growth", 30, "📖", Color(0xFF4B3FA8), Color(0xFF17B8A6))
    )

    val week: List<WeekDay> = listOf(
        WeekDay("S", 22, false, true),
        WeekDay("M", 23, false, true),
        WeekDay("T", 24, true, false),
        WeekDay("W", 25, false, false),
        WeekDay("T", 26, false, false),
        WeekDay("F", 27, false, false),
        WeekDay("S", 28, false, false)
    )

    val quotes: List<Pair<String, String>> = listOf(
        "Har bada safar ek chhote kadam se shuru hota hai." to "Aaj ka vichar",
        "Motivation aapko shuru karta hai, aadat aapko aage le jaati hai." to "Yaad rakhein",
        "Perfect nahi, consistent banein." to "Aaj ka mantra"
    )

    private val genericSteps = listOf(
        "Pehla kadam" to "Aaj hi shuru karein",
        "3 din" to "Consistency build karein",
        "Aadha safar" to "Aadhe raaste par",
        "Aakhri push" to "Bas thoda aur"
    )

    fun journeyFrom(challenge: Challenge): Journey = Journey(
        id = (journeys.maxOfOrNull { it.id } ?: 0) + 1 + challenge.id,
        title = challenge.title,
        subtitle = "${challenge.days} din ka safar · din 0",
        emoji = challenge.emoji,
        streak = 0,
        totalDays = challenge.days,
        gradientStart = challenge.gradientStart,
        gradientEnd = challenge.gradientEnd,
        milestones = genericSteps.map { (title, note) -> Milestone(title, note, false) }
    )
}
