package edu.pe.tecsup.Santos.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.pe.tecsup.Santos.data.model.Instructor
import edu.pe.tecsup.Santos.viewmodel.InstructorViewModel

@Composable
fun InstructorListScreen(viewModel: InstructorViewModel) {
    val instructorsState = viewModel.instructors.collectAsState()

    Card(modifier = Modifier.fillMaxWidth().padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Lista de Instructores",
                style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(instructorsState.value) {instructor ->
                    InstructorRow(instructor, viewModel)
                    Divider(modifier = Modifier.padding(vertical = 4.dp))
                }
            }
        }
    }
}

@Composable
fun InstructorRow(instructor: Instructor, viewModel: InstructorViewModel) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "${instructor.apellido}, ${instructor.nombre}",
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Horas dictadas: ${instructor.horasDictadas}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Pago por hora: S/. ${instructor.pagoPorHora}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        Spacer(modifier = Modifier.width(8.dp))
        Button(
            onClick = { viewModel.deleteInstructor(instructor) }
        ) {
            Text("Eliminar")
        }
    }
}