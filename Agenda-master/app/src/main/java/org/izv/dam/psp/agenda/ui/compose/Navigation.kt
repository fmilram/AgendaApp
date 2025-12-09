package org.izv.dam.psp.agenda.ui.compose

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.izv.dam.psp.agenda.ui.ContactViewModel

@Composable
fun Navigation(vm: ContactViewModel, innerPadding: PaddingValues) {

    val navController = rememberNavController()

    NavHost(navController, startDestination = "home-screen") {

        composable("home-screen") {
            HomeScreen(navController, vm, innerPadding)
        }

        composable("add-contact") {
            AddContact(navController, vm, innerPadding)
        }

        composable("edit-contact/{id}") { backStack ->
            val id = backStack.arguments?.getString("id")?.toLong()!!
            vm.openContact(id)
            EditContact(navController, vm, innerPadding)
        }
    }
}
