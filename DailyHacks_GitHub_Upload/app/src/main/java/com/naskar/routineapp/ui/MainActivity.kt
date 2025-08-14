package com.naskar.routineapp.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.naskar.routineapp.data.RoutineItem
import java.util.Calendar
import android.app.TimePickerDialog
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {
    private val vm: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { App(vm) }
    }
}

@Composable
fun App(vm: MainViewModel) {
    Surface(Modifier.fillMaxSize()) {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            Text("Daily hacks", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            AddBar(onAdd = { title, h, m -> vm.add(title, h, m) })
            Spacer(Modifier.height(12.dp))
            val items by vm.items.collectAsState()
            LazyColumn { items(items) { it -> ItemRow(it, onDelete = { vm.delete(it) }) } }
        }
    }
}

@Composable
fun AddBar(onAdd:(String,Int,Int)->Unit) {
    var title by remember { mutableStateOf("") }
    var timeText by remember { mutableStateOf("Pick time") }
    var hh by remember { mutableStateOf(-1) }
    var mm by remember { mutableStateOf(-1) }
    val ctx = LocalContext.current
    fun openPicker() {
        val cal = Calendar.getInstance()
        TimePickerDialog(ctx, { _, h, m -> hh = h; mm = m; timeText = "%02d:%02d".format(h,m) }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show()
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(value=title, onValueChange={title=it}, modifier=Modifier.weight(1f), label={ Text("Activity") })
        Spacer(Modifier.width(8.dp))
        Button(onClick={ openPicker() }) { Text(timeText) }
        Spacer(Modifier.width(8.dp))
        Button(onClick={ if(title.isNotBlank()&&hh>=0){ onAdd(title.trim(), hh, mm); title=""; timeText="Pick time"; hh=-1; mm=-1 } }){ Text("Save") }
    }
}

@Composable
fun ItemRow(item: RoutineItem, onDelete: (RoutineItem)->Unit) {
    Card(Modifier.fillMaxWidth().padding(4.dp)) {
        Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(item.title)
                Text("%02d:%02d".format(item.hour, item.minute))
            }
            TextButton(onClick={ onDelete(item) }) { Text("Delete") }
        }
    }
}
