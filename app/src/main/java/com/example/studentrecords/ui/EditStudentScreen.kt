package com.example.studentrecords.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import androidx.compose.ui.graphics.Color
import com.example.studentrecords.util.validateStudent

@Composable
fun EditStudentScreen(viewModel: StudentViewModel, studentId: Int, onDone: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var yearText by remember { mutableStateOf("") }
    var student by remember { mutableStateOf<Student?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    var showDelete by remember { mutableStateOf(false) }


    LaunchedEffect(studentId) {
        val s = viewModel.getStudent(studentId)
        if (s != null) {
            student = s
            name = s.name
            course = s.course
            yearText = s.yearLevel.toString()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Edit Student", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = name, onValueChange = { name = it },
            label = { Text("Name") }, modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = course, onValueChange = { course = it },
            label = { Text("Course") }, modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = yearText, onValueChange = { yearText = it },
            label = { Text("Year level (1-5)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        error?.let { Text(it, color = Color.Red) }

        Button(onClick = {
            val message = validateStudent(name, course, yearText)
            val year = yearText.trim().toIntOrNull()
            if (message != null) {
                error = message
            } else if (year == null) {
                error = "Year must be a number"
            } else {
                student?.let { s ->
                    viewModel.updateStudent(
                        s.copy(name = name.trim(), course = course.trim(), yearLevel = year)
                    )
                    onDone()
                }
            }
        }) { Text("Save") }

        OutlinedButton(onClick = { showDelete = true }) {
            Text("Delete", color = Color.Red)
        }

        OutlinedButton(onClick = onDone) { Text("Cancel") }

        if (showDelete) {
            student?.let { s ->
                DeleteConfirmDialog(
                    studentName = s.name,
                    onConfirm = {
                        viewModel.deleteStudent(s)
                        showDelete = false
                        onDone()
                    },
                    onDismiss = { showDelete = false }
                )
            }
        }
    }
}