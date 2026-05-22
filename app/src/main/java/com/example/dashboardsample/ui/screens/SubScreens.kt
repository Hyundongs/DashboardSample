package com.example.dashboardsample.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dashboardsample.ui.viewmodels.*

@Composable
fun DeviceInfoScreen(viewModel: DeviceInfoViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("Device Status", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("CPU Usage", style = MaterialTheme.typography.titleMedium)
                LinearProgressIndicator(
                    progress = { state.cpuUsage },
                    modifier = Modifier.fillMaxWidth().height(8.dp),
                )
                Text("${(state.cpuUsage * 100).toInt()}%", modifier = Modifier.align(Alignment.End))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Memory Usage", style = MaterialTheme.typography.titleMedium)
                LinearProgressIndicator(
                    progress = { state.memoryUsed.toFloat() / state.memoryTotal },
                    modifier = Modifier.fillMaxWidth().height(8.dp),
                )
                Text("${state.memoryUsed} MB / ${state.memoryTotal} MB", modifier = Modifier.align(Alignment.End))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Network", style = MaterialTheme.typography.titleMedium)
                Text("IP: ${state.networkIp}")
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Up: ${String.format("%.1f", state.networkUp)} KB/s")
                    Text("Down: ${String.format("%.1f", state.networkDown)} KB/s")
                }
            }
        }
    }
}

@Composable
fun ProcessInfoScreen(viewModel: ProcessInfoViewModel = viewModel()) {
    val processes by viewModel.processes.collectAsState()

    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("Active Processes", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        
        Row(modifier = Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("PID", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Text("NAME", fontWeight = FontWeight.Bold, modifier = Modifier.weight(2f))
            Text("CPU%", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
            Text("MEM%", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        }
        
        HorizontalDivider()

        LazyColumn {
            items(processes) { proc ->
                Row(modifier = Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("${proc.pid}", modifier = Modifier.weight(1f))
                    Text(proc.name, modifier = Modifier.weight(2f))
                    Text("${String.format("%.1f", proc.cpu)}", modifier = Modifier.weight(1f))
                    Text("${String.format("%.1f", proc.memory)}", modifier = Modifier.weight(1f))
                }
                HorizontalDivider(thickness = 0.5.dp)
            }
        }
    }
}

@Composable
fun SensorInfoScreen(viewModel: SensorInfoViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("Sensors & Motors", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Text("IMU Data", style = MaterialTheme.typography.titleMedium)
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
            Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Roll")
                    Text("${String.format("%.2f", state.imu.roll)}°")
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Pitch")
                    Text("${String.format("%.2f", state.imu.pitch)}°")
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Yaw")
                    Text("${String.format("%.2f", state.imu.yaw)}°")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("Motors (10)", style = MaterialTheme.typography.titleMedium)
        
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 150.dp),
            contentPadding = PaddingValues(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.motors) { motor ->
                Card {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(8.dp).background(if (motor.status == "Running") Color.Green else Color.Red))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Motor ${motor.id}", fontWeight = FontWeight.Bold)
                        }
                        Text("Speed: ${motor.speed} RPM")
                        Text("Temp: ${String.format("%.1f", motor.temp)}°C")
                    }
                }
            }
        }
    }
}

@Composable
fun PropertyScreen(viewModel: PropertyViewModel = viewModel()) {
    val properties by viewModel.properties.collectAsState()

    Column(modifier = Modifier.padding(16.dp).fillMaxSize()) {
        Text("System Properties", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(properties) { prop ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(prop.key, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text(prop.value, style = MaterialTheme.typography.bodyLarge)
                        Text(prop.description, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun CameraScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator(color = Color.White)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Streaming from Jetson Orin...", color = Color.White)
            }
        }
        
        Surface(
            modifier = Modifier.fillMaxWidth().height(100.dp),
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Row(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(onClick = { /* Stop */ }, colors = ButtonDefaults.buttonColors(containerColor = Color.Red)) {
                    Text("STOP")
                }
                Spacer(modifier = Modifier.width(16.dp))
                Button(onClick = { /* Capture */ }) {
                    Text("CAPTURE")
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun DeviceInfoScreenPreview() {
    DeviceInfoScreen()
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
fun SensorInfoScreenPreview() {
    SensorInfoScreen()
}
