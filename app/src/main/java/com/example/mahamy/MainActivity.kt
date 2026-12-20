package com.example.mahamy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mahamy.ui.theme.MahamyTheme

private data class Task(val title: String, val isDone: Boolean = false)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MahamyTheme { TasksScreen() } }
    }
}

@Composable
fun TasksScreen() {
    val tasks = remember { mutableStateListOf<Task>() }
    var newTask by remember { mutableStateOf("") }
    val mocha = Color(0xFF806653)

    Scaffold(containerColor = Color(0xFFFAF8F5)) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text("مهامي", fontSize = 30.sp, color = mocha)
            Spacer(Modifier.height(20.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Button(
                    onClick = {
                        val title = newTask.trim()
                        if (title.isNotEmpty()) {
                            tasks.add(Task(title))
                            newTask = ""
                        }
                    },
                    shape = RoundedCornerShape(12.dp)
                ) { Text("إضافة") }
                OutlinedTextField(
                    value = newTask,
                    onValueChange = { newTask = it },
                    modifier = Modifier.weight(1f).padding(start = 10.dp),
                    label = { Text("اكتب مهمة جديدة") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp)
                )
            }
            Spacer(Modifier.height(20.dp))
            if (tasks.isEmpty()) Text("لا توجد مهام بعد", color = mocha)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                itemsIndexed(tasks) { index, task ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        shape = RoundedCornerShape(14.dp),
                        shadowElevation = 1.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(onClick = { tasks.removeAt(index) }, shape = RoundedCornerShape(10.dp)) {
                                Text("حذف")
                            }
                            Text(
                                text = task.title,
                                modifier = Modifier.weight(1f).padding(horizontal = 8.dp),
                                color = if (task.isDone) Color.Gray else Color(0xFF3D342E),
                                textDecoration = if (task.isDone) TextDecoration.LineThrough else TextDecoration.None
                            )
                            Checkbox(
                                checked = task.isDone,
                                onCheckedChange = { checked -> tasks[index] = task.copy(isDone = checked) }
                            )
                        }
                    }
                }
            }
        }
    }
}
