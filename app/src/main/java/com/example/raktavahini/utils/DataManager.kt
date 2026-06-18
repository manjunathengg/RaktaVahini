package com.example.raktavahini.utils

import com.example.raktavahini.models.Donor

object DataManager {
    val donors = mutableListOf<Donor>()
    var loggedInUser: Donor? = null

    init {
        // Add some dummy data for testing
        donors.add(Donor("1", "Manjunath", "O+", "9876543210", "Bangalore", "2023-01-01", true, true))
        donors.add(Donor("2", "Rahul", "A+", "9876543211", "Mysore", "2023-10-10", true, true))
    }
}
