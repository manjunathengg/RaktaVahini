package com.example.raktavahini.activities

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import com.example.raktavahini.R
import com.example.raktavahini.models.Donor
import com.example.raktavahini.utils.DataManager
import com.example.raktavahini.utils.DateUtils
import java.util.*

class ProfileActivity : AppCompatActivity() {

    private var donor: Donor? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        donor = DataManager.loggedInUser

        val tvName = findViewById<TextView>(R.id.tvProfileName)
        val tvBloodGroup = findViewById<TextView>(R.id.tvProfileBloodGroup)
        val tvStatus = findViewById<TextView>(R.id.tvProfileStatus)
        val switchAvailable = findViewById<SwitchCompat>(R.id.switchAvailable)
        val btnUpdateDate = findViewById<Button>(R.id.btnUpdateDonationDate)

        if (donor != null) {
            updateUI(tvName, tvBloodGroup, tvStatus, switchAvailable)

            switchAvailable.setOnCheckedChangeListener { _, isChecked ->
                val index = DataManager.donors.indexOfFirst { it.id == donor?.id }
                if (index != -1) {
                    val updatedDonor = DataManager.donors[index].copy(isAvailable = isChecked)
                    DataManager.donors[index] = updatedDonor
                    DataManager.loggedInUser = updatedDonor
                    donor = updatedDonor
                }
            }

            btnUpdateDate.setOnClickListener {
                showDatePicker { selectedDate ->
                    val index = DataManager.donors.indexOfFirst { it.id == donor?.id }
                    if (index != -1) {
                        val isEligible = DateUtils.isEligible(selectedDate)
                        val updatedDonor = DataManager.donors[index].copy(
                            lastDonationDate = selectedDate,
                            eligible = isEligible
                        )
                        DataManager.donors[index] = updatedDonor
                        DataManager.loggedInUser = updatedDonor
                        donor = updatedDonor
                        updateUI(tvName, tvBloodGroup, tvStatus, switchAvailable)
                        Toast.makeText(this, "Last donation date updated", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        } else {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun updateUI(tvName: TextView, tvBloodGroup: TextView, tvStatus: TextView, switchAvailable: SwitchCompat) {
        donor?.let {
            tvName.text = "Name: ${it.name}"
            tvBloodGroup.text = "Blood Group: ${it.bloodGroup}"
            switchAvailable.isChecked = it.isAvailable
            
            val isEligible = DateUtils.isEligible(it.lastDonationDate)
            if (isEligible) {
                tvStatus.text = "Eligibility: Eligible"
                tvStatus.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))
            } else {
                tvStatus.text = "Eligibility: Not Eligible (Wait 90 days)"
                tvStatus.setTextColor(resources.getColor(android.R.color.holo_red_dark, null))
            }
        }
    }

    private fun showDatePicker(onDateSelected: (String) -> Unit) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(this, { _, y, m, d ->
            val date = String.format(Locale.getDefault(), "%04d-%02d-%02d", y, m + 1, d)
            onDateSelected(date)
        }, year, month, day).show()
    }
}
