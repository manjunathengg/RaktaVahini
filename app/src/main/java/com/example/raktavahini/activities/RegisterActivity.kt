package com.example.raktavahini.activities

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.raktavahini.R
import com.example.raktavahini.models.Donor
import com.example.raktavahini.utils.DataManager
import com.example.raktavahini.utils.DateUtils
import java.util.UUID

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etName = findViewById<EditText>(R.id.etName)
        val spinnerBloodGroup = findViewById<Spinner>(R.id.spinnerBloodGroup)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etLocation = findViewById<EditText>(R.id.etLocation)
        val etLastDonation = findViewById<EditText>(R.id.etLastDonation)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitRegistration)

        btnSubmit.setOnClickListener {
            val name = etName.text.toString()
            val bloodGroup = spinnerBloodGroup.selectedItem.toString()
            val phone = etPhone.text.toString()
            val location = etLocation.text.toString()
            val lastDonation = etLastDonation.text.toString()

            if (name.isNotEmpty() && phone.isNotEmpty() && location.isNotEmpty()) {
                val userId = UUID.randomUUID().toString()
                val isEligible = DateUtils.isEligible(lastDonation)
                val donor = Donor(userId, name, bloodGroup, phone, location, lastDonation, true, isEligible)
                
                DataManager.donors.add(donor)
                DataManager.loggedInUser = donor
                
                Toast.makeText(this, "Registered successfully!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
