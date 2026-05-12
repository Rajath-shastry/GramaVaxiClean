package com.example.gramavaxiclean

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AnimalAdapter(
    private val animalList: List<Animal>
) : RecyclerView.Adapter<AnimalAdapter.AnimalViewHolder>() {

    class AnimalViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val txtName: TextView =
            itemView.findViewById(R.id.txtName)

        val txtType: TextView =
            itemView.findViewById(R.id.txtType)

        val txtOwner: TextView =
            itemView.findViewById(R.id.txtOwner)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AnimalViewHolder {

        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.animal_item,
                    parent,
                    false
                )

        return AnimalViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: AnimalViewHolder,
        position: Int
    ) {

        val animal =
            animalList[position]

        holder.txtName.text =
            animal.name

        holder.txtType.text =
            "Type: ${animal.type}"

        holder.txtOwner.text =
            "Owner: ${animal.owner}"
    }

    override fun getItemCount(): Int {

        return animalList.size
    }
}