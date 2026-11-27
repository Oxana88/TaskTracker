package com.example.tasktracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

data class Task(
    val title: String,
    val isCompleted: Boolean = false
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                TaskTrackerApp()
            }
        }
    }
}

@Composable
fun TaskTrackerApp() {
    var input by remember { mutableStateOf("") }
    var showCompletedOnly by remember { mutableStateOf(false) }
    val tasks = remember { mutableStateListOf<Task>() }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Task Tracker",
                style = MaterialTheme.typography.headlineMedium
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("Task name") },
                    singleLine = true,
                    modifier = Modifier
                        .weight(1f)
                        .semantics {
                            contentDescription = "task_input"
                        }
                )

                Button(
                    onClick = {
                        val title = input.trim()
                        if (title.isNotEmpty()) {
                            tasks.add(Task(title = title))
                            input = ""
                        }
                    },
                    modifier = Modifier.semantics {
                        contentDescription = "add_task_button"
                    }
                ) {
                    Text("Add")
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { showCompletedOnly = false },
                    modifier = Modifier.semantics {
                        contentDescription = "tab_all"
                    }
                ) {
                    Text("All")
                }

                OutlinedButton(
                    onClick = { showCompletedOnly = true },
                    modifier = Modifier.semantics {
                        contentDescription = "tab_completed"
                    }
                ) {
                    Text("Completed")
                }
            }

            val visibleTasks = if (showCompletedOnly) {
                tasks.filter { it.isCompleted }
            } else {
                tasks
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (visibleTasks.isEmpty()) {
                    Text("No tasks")
                }

                visibleTasks.forEach { task ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = task.title,
                            modifier = Modifier
                                .weight(1f)
                                .padding(top = 12.dp)
                                .semantics {
                                    contentDescription = "task_${task.title}"
                                }
                        )

                        Button(
                            onClick = {
                                val index = tasks.indexOfFirst {
                                    it.title == task.title
                                }
                                if (index >= 0) {
                                    tasks[index] =
                                        tasks[index].copy(isCompleted = true)
                                }
                            },
                            enabled = !task.isCompleted,
                            modifier = Modifier.semantics {
                                contentDescription = "complete_${task.title}"
                            }
                        ) {
                            Text(if (task.isCompleted) "Done" else "Complete")
                        }
                    }
                }
            }
        }
    }
}