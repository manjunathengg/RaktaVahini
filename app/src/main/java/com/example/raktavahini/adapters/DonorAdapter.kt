package com.example.raktavahini.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.raktavahini.R
import com.example.raktavahini.models.Donor

class DonorAdapter(private var donorList: List<Donor>) :
    RecyclerView.Adapter<DonorAdapter.DonorViewHolder>() {

    class DonorViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tvDonorName)
        val tvBloodGroup: TextView = view.findViewById(R.id.tvDonorBloodGroup)
        val tvLocation: TextView = view.findViewById(R.id.tvDonorLocation)
        val tvPhone: TextView = view.findViewById(R.id.tvDonorPhone)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DonorViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_donor, parent, false)
        return DonorViewHolder(view)
    }

    override fun onBindViewHolder(holder: DonorViewHolder, position: Int) {
        val donor = donorList[position]
        holder.tvName.text = donor.name
        holder.tvBloodGroup.text = "Blood Group: ${donor.bloodGroup}"
        holder.tvLocation.text = "Location: ${donor.location}"
        holder.tvPhone.text = "Phone: ${donor.phoneNumber}"
    }

    override fun getItemCount(): Int = donorList.size

    fun updateList(newList: List<Donor>) {
        donorList = newList
        notifyDataSetChanged()
    }
}
