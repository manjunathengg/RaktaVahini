package com.example.raktavahini.activities

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.raktavahini.R
import com.example.raktavahini.adapters.DonorAdapter
import com.example.raktavahini.models.Donor
import com.example.raktavahini.utils.DataManager
import com.example.raktavahini.utils.DateUtils

class SearchDonorActivity : AppCompatActivity() {

    private lateinit var adapter: DonorAdapter
    private val donorList = mutableListOf<Donor>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_donor)

        val spinner = findViewById<Spinner>(R.id.spinnerSearchBloodGroup)
        val recyclerView = findViewById<RecyclerView>(R.id.rvDonors)
        
        adapter = DonorAdapter(donorList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedGroup = parent?.getItemAtPosition(position).toString()
                filterDonors(selectedGroup)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        loadDonors()
    }

    private fun loadDonors() {
        donorList.clear()
        for (donor in DataManager.donors) {
            // Re-check eligibility based on current date
            val currentEligible = DateUtils.isEligible(donor.lastDonationDate)
            donorList.add(donor.copy(eligible = currentEligible))
        }
        val spinner = findViewById<Spinner>(R.id.spinnerSearchBloodGroup)
        filterDonors(spinner.selectedItem.toString())
    }

    private fun filterDonors(bloodGroup: String) {
        val filteredList = donorList.filter { 
            it.bloodGroup == bloodGroup && it.isAvailable && it.eligible 
        }
        adapter.updateList(filteredList)
    }
}
