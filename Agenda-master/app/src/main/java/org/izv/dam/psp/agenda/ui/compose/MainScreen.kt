package org.izv.dam.psp.agenda.ui.compose

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.layout.PaddingValues
import org.izv.dam.psp.agenda.ui.ContactViewModel

@Composable
fun MainScreen() {
    val vm: ContactViewModel = viewModel()

    Scaffold { innerPadding ->
        Navigation(vm, innerPadding)
    }
}
