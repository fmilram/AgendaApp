@Composable
fun HomeScreen(navController: NavController, vm: ContactViewModel, innerPadding: PaddingValues) {
    val contacts by vm.contacts.collectAsState()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
    ) {

        if (contacts.isEmpty()) {
            Text("No contacts found.")
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(contacts) { contact ->
                    Item(contact) {
                        navController.navigate("edit-contact/${contact.id}")
                    }
                }
            }
        }

        Button(onClick = { navController.navigate("add-contact") }) {
            Text("Add contact")
        }
    }
}
