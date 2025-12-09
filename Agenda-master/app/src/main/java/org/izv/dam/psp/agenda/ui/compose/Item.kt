@Composable
fun Item(contact: Contact, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().padding(4.dp)) {
        Text("${contact.name} - ${contact.phone}")
    }
}
