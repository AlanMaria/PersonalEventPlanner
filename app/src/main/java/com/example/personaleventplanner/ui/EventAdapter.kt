package com.example.personaleventplanner.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.personaleventplanner.R
import com.example.personaleventplanner.data.Event
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class EventAdapter(
    private var eventList: List<Event>,
    private val onDeleteClick: (Event) -> Unit,
    private val onEditClick: (Event) -> Unit
) : RecyclerView.Adapter<EventAdapter.EventViewHolder>() {

    class EventViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textTitle: TextView = itemView.findViewById(R.id.textTitle)
        val textCategory: TextView = itemView.findViewById(R.id.textCategory)
        val textLocation: TextView = itemView.findViewById(R.id.textLocation)
        val textDate: TextView = itemView.findViewById(R.id.textDate)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
        val btnEdit: Button = itemView.findViewById(R.id.btnEdit)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_event, parent, false)
        return EventViewHolder(view)
    }

    override fun getItemCount(): Int = eventList.size

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        val event = eventList[position]

        holder.textTitle.text = event.title
        holder.textCategory.text = "Category: ${event.category}"
        holder.textLocation.text = "Location: ${event.location}"

        val formattedDate = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            .format(Date(event.dateTime))
        holder.textDate.text = "Date: $formattedDate"

        holder.btnDelete.setOnClickListener {
            onDeleteClick(event)
        }

        holder.btnEdit.setOnClickListener {
            onEditClick(event)
        }
    }

    fun updateData(newList: List<Event>) {
        eventList = newList
        notifyDataSetChanged()
    }
}