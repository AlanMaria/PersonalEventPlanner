package com.example.personaleventplanner.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.personaleventplanner.R
import com.example.personaleventplanner.data.Event
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AddEditEventFragment : Fragment(R.layout.fragment_add_edit_event) {

    private val viewModel: EventViewModel by activityViewModels()
    private var editingEventId: Int = -1

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val title = view.findViewById<EditText>(R.id.editTitle)
        val location = view.findViewById<EditText>(R.id.editLocation)
        val date = view.findViewById<EditText>(R.id.editDate)
        val spinner = view.findViewById<Spinner>(R.id.spinnerCategory)
        val btn = view.findViewById<Button>(R.id.btnSave)

        val calendar = Calendar.getInstance()

        val categories = listOf("Work", "Social", "Travel")
        spinner.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            categories
        )

        editingEventId = arguments?.getInt("eventId", -1) ?: -1

        if (editingEventId != -1) {
            btn.text = "Update Event"

            lifecycleScope.launch {
                val existingEvent = viewModel.getEventById(editingEventId)
                existingEvent?.let { event ->
                    title.setText(event.title)
                    location.setText(event.location)

                    val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    date.setText(dateFormat.format(event.dateTime))

                    calendar.timeInMillis = event.dateTime

                    val categoryPosition = categories.indexOf(event.category)
                    if (categoryPosition >= 0) {
                        spinner.setSelection(categoryPosition)
                    }
                }
            }
        }

        date.setOnClickListener {
            val datePicker = DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    calendar.set(Calendar.YEAR, year)
                    calendar.set(Calendar.MONTH, month)
                    calendar.set(Calendar.DAY_OF_MONTH, day)
                    date.setText("$day/${month + 1}/$year")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }

        btn.setOnClickListener {
            if (title.text.isEmpty()) {
                Toast.makeText(requireContext(), "Title required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (date.text.isEmpty()) {
                Toast.makeText(requireContext(), "Date required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (calendar.timeInMillis < System.currentTimeMillis() && editingEventId == -1) {
                Toast.makeText(requireContext(), "Cannot select past date", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val event = Event(
                id = if (editingEventId == -1) 0 else editingEventId,
                title = title.text.toString(),
                category = spinner.selectedItem.toString(),
                location = location.text.toString(),
                dateTime = calendar.timeInMillis
            )

            if (editingEventId == -1) {
                viewModel.insert(event)
                Toast.makeText(requireContext(), "Event Added", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.update(event)
                Toast.makeText(requireContext(), "Event Updated", Toast.LENGTH_SHORT).show()
            }

            title.text.clear()
            location.text.clear()
            date.text.clear()

            findNavController().navigate(R.id.eventListFragment)
        }
    }
}