package org.izv.dam.psp.agenda.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.izv.dam.psp.agenda.data.ContactRepository
import org.izv.dam.psp.agenda.model.Contact

class ContactViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ContactRepository(application)

    private val _contacts = MutableStateFlow<List<Contact>>(emptyList())
    val contacts: StateFlow<List<Contact>> get() = _contacts

    private val _current = MutableStateFlow<Contact?>(null)
    val current: StateFlow<Contact?> get() = _current

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _contacts.value = repository.listContacts()
        }
    }

    fun add(name: String, phone: String) {
        viewModelScope.launch {
            repository.addContact(name, phone)
            load()
        }
    }

    fun openContact(id: Long) {
        _current.value = _contacts.value.find { it.id == id }
    }

    fun update(id: Long, name: String, phone: String) {
        viewModelScope.launch {
            repository.updateContact(Contact(id, name, phone))
            load()
        }
    }

    fun delete(id: Long) {
        viewModelScope.launch {
            repository.deleteContact(id)
            load()
        }
    }
}
