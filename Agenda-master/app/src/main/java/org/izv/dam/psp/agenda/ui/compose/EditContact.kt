@Composable
fun EditContact(navController: NavController, vm: ContactViewModel, innerPadding: PaddingValues) {
    val contact by vm.current.collectAsState()

    if (contact == null) {
        Text("Contact not found")
        return
    }

    var name by remember { mutableStateOf(contact!!.name) }
    var phone by remember { mutableStateOf(contact!!.phone) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize().padding(innerPadding)
    ) {

        Text("Edit contact")

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") })

        Button(onClick = {
            vm.update(contact!!.id, name, phone)
            navController.popBackStack()
        }) {
            Text("Edit")
        }

        Button(onClick = {
            vm.delete(contact!!.id)
            navController.popBackStack()
        }) {
            Text("Delete")
        }

        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}
