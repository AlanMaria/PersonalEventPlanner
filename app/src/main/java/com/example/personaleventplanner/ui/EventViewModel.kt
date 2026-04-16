package com.example.personaleventplanner.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.personaleventplanner.data.Event
import com.example.personaleventplanner.data.EventDatabase
import kotlinx.coroutines.launch

class EventViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = EventDatabase.getDatabase(application).eventDao()
    val allEvents = dao.getAllEvents()

    fun insert(event: Event) = viewModelScope.launch {
        dao.insert(event)
    }

    fun delete(event: Event) = viewModelScope.launch {
        dao.delete(event)
    }

    fun update(event: Event) = viewModelScope.launch {
        dao.update(event)
    }

    suspend fun getEventById(id: Int): Event? {
        return dao.getEventById(id)
    }
}