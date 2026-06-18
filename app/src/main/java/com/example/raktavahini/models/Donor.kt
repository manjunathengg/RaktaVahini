package com.example.raktavahini.models

data class Donor(
    val id: String? = null,
    val name: String? = null,
    val bloodGroup: String? = null,
    val phoneNumber: String? = null,
    val location: String? = null,
    val lastDonationDate: String? = null,
    val isAvailable: Boolean = true,
    val eligible: Boolean = true
)
