package com.example.raktavahini.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

object DateUtils {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    fun isEligible(lastDonationDate: String?): Boolean {
        if (lastDonationDate.isNullOrEmpty()) return true
        
        return try {
            val lastDate = dateFormat.parse(lastDonationDate) ?: return true
            val currentDate = Date()
            val diffInMillies = currentDate.time - lastDate.time
            if (diffInMillies < 0) return true // Future date? Assume eligible

            val diffInDays = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS)
            diffInDays >= 90
        } catch (e: Exception) {
            true
        }
    }
}
