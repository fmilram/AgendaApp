@Composable
fun AddContact(navController: NavController, vm: ContactViewModel, innerPadding: PaddingValues) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize().padding(innerPadding)
    ) {
        Text("Add contact")

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") })

        Button(onClick = {
            vm.add(name, phone)
            navController.popBackStack()
        }) {
            Text("Add")
        }

        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}
