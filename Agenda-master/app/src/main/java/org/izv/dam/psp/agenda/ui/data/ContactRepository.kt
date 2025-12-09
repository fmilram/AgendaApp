package org.izv.dam.psp.agenda.data

import android.content.Context
import org.izv.dam.psp.agenda.model.Contact
import java.io.File

class ContactRepository(private val context: Context) {

    private val file = File(context.filesDir, "contacts.csv")

    init {
        if (!file.exists()) file.createNewFile()
    }

    fun listContacts(): List<Contact> {
        return file.readLines()
            .filter { it.isNotBlank() }
            .map {
                val parts = it.split(";")
                Contact(
                    id = parts[0].toLong(),
                    name = parts[1],
                    phone = parts[2]
                )
            }
    }

    fun addContact(name: String, phone: String) {
        val id = System.currentTimeMillis()
        file.appendText("$id;$name;$phone\n")
    }

    fun updateContact(contact: Contact) {
        val all = listContacts().toMutableList()
        val index = all.indexOfFirst { it.id == contact.id }
        if (index != -1) {
            all[index] = contact
            saveAll(all)
        }
    }

    fun deleteContact(id: Long) {
        val all = listContacts().filter { it.id != id }
        saveAll(all)
    }

    private fun saveAll(list: List<Contact>) {
        file.writeText("")
        list.forEach {
            file.appendText("${it.id};${it.name};${it.phone}\n")
        }
    }
}
