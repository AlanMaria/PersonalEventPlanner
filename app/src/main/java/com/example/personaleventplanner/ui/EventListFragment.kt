package com.example.personaleventplanner.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.personaleventplanner.R

class EventListFragment : Fragment(R.layout.fragment_event_list) {

    private val viewModel: EventViewModel by activityViewModels()
    private lateinit var adapter: EventAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewEvents)

        adapter = EventAdapter(
            emptyList(),
            onDeleteClick = { event ->
                viewModel.delete(event)
                Toast.makeText(requireContext(), "Event deleted", Toast.LENGTH_SHORT).show()
            },
            onEditClick = { event ->
                val bundle = bundleOf("eventId" to event.id)
                findNavController().navigate(R.id.addEditEventFragment, bundle)
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        viewModel.allEvents.observe(viewLifecycleOwner) { events ->
            adapter.updateData(events)
        }
    }
}