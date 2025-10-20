package com.example.canadasalah.domain

import android.annotation.SuppressLint
import java.time.LocalTime


data class PrayerTime(
    val name: String,
    val time: LocalTime?,
    val isNextPrayer: Boolean = false,
    val iconRes: Int? = null
)

    @SuppressLint("NewApi")
     fun generatePrayerTimes(): List<PrayerTime> {
        return listOf(
            PrayerTime("Fajr", LocalTime.of(5, 30)),
            PrayerTime("Sunrise", LocalTime.of(6, 45)),
            PrayerTime("Dhuhr", LocalTime.of(12, 30), isNextPrayer = true),
            PrayerTime("Asr", LocalTime.of(15, 45)),
            PrayerTime("Maghrib", LocalTime.of(18, 20)),
            PrayerTime("Isha", LocalTime.of(19, 45))
        )
    }
