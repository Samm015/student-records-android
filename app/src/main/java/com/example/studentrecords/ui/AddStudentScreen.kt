package com.example.studentrecords.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.ui.theme.StudentRecordsTheme
import com.example.studentrecords.util.validateStudent

@Composable
fun AddStudentScreen(viewModel: StudentViewModel, onDone: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var yearText by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    AddStudentForm(
        name = name,
        course = course,
        yearText = yearText,
        errorMessage = errorMessage,
        onNameChange = {
            name = it
            errorMessage = null
        },
        onCourseChange = {
            course = it
            errorMessage = null
        },
        onYearChange = {
            yearText = it
            errorMessage = null
        },
        onSaveClick = {
            val error = validateStudent(name, course, yearText)
            if (error != null) {
                errorMessage = error
            } else {
                viewModel.addStudent(
                    Student(
                        name = name.trim(),
                        course = course.trim(),
                        yearLevel = yearText.trim().toInt()
                    )
                )
                onDone()
            }
        },
        onCancelClick = onDone
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddStudentForm(
    name: String,
    course: String,
    yearText: String,
    errorMessage: String?,
    onNameChange: (String) -> Unit,
    onCourseChange: (String) -> Unit,
    onYearChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Add Student") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = onNameChange,
                label = { Text("Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = course,
                onValueChange = onCourseChange,
                label = { Text("Course") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = yearText,
                onValueChange = onYearChange,
                label = { Text("Year Level (1-5)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            if (errorMessage != null) {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onCancelClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancel")
                }
                Button(
                    onClick = onSaveClick,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Save")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AddStudentFormPreview() {
    StudentRecordsTheme {
        AddStudentForm(
            name = "Juan Dela Cruz",
            course = "BSIT",
            yearText = "2",
            errorMessage = null,
            onNameChange = {},
            onCourseChange = {},
            onYearChange = {},
            onSaveClick = {},
            onCancelClick = {}
        )
    }
}