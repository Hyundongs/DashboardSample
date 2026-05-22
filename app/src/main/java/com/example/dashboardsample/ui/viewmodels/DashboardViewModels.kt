package com.example.dashboardsample.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

// Device Info Data Model
data class DeviceInfoState(
    val cpuUsage: Float = 0f,
    val memoryUsed: Long = 0,
    val memoryTotal: Long = 16384, // 16GB
    val networkIp: String = "192.168.1.10",
    val networkUp: Float = 0f,
    val networkDown: Float = 0f
)

class DeviceInfoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DeviceInfoState())
    val uiState = _uiState.asStateFlow()

    init {
        updateData()
    }

    private fun updateData() {
        viewModelScope.launch {
            while (true) {
                _uiState.value = _uiState.value.copy(
                    cpuUsage = Random.nextFloat(),
                    memoryUsed = (Random.nextFloat() * 12000).toLong(),
                    networkUp = Random.nextFloat() * 100,
                    networkDown = Random.nextFloat() * 100
                )
                delay(2000)
            }
        }
    }
}

// Process Info Data Model
data class ProcessInfo(
    val pid: Int,
    val name: String,
    val cpu: Float,
    val memory: Float
)

class ProcessInfoViewModel : ViewModel() {
    private val _processes = MutableStateFlow<List<ProcessInfo>>(emptyList())
    val processes = _processes.asStateFlow()

    init {
        updateData()
    }

    private fun updateData() {
        viewModelScope.launch {
            val names = listOf("systemd", "dockerd", "python3", "ros2", "node", "chrome", "bash", "top", "nvtop", "camera_node")
            while (true) {
                _processes.value = names.mapIndexed { index, name ->
                    ProcessInfo(
                        pid = 1000 + index,
                        name = name,
                        cpu = Random.nextFloat() * 10,
                        memory = Random.nextFloat() * 5
                    )
                }.sortedByDescending { it.cpu }
                delay(3000)
            }
        }
    }
}

// Sensor Info Data Model
data class MotorState(
    val id: Int,
    val speed: Int,
    val temp: Float,
    val status: String
)

data class ImuData(
    val roll: Float,
    val pitch: Float,
    val yaw: Float
)

data class SensorState(
    val motors: List<MotorState> = emptyList(),
    val imu: ImuData = ImuData(0f, 0f, 0f),
    val camera3dConnected: Boolean = true,
    val systemStatus: String = "Normal"
)

class SensorInfoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(SensorState())
    val uiState = _uiState.asStateFlow()

    init {
        // Initialize 10 motors
        _uiState.value = _uiState.value.copy(
            motors = (1..10).map { MotorState(it, 0, 40f, "Idle") }
        )
        updateData()
    }

    private fun updateData() {
        viewModelScope.launch {
            while (true) {
                _uiState.value = _uiState.value.copy(
                    motors = _uiState.value.motors.map { 
                        it.copy(
                            speed = (Random.nextFloat() * 3000).toInt(),
                            temp = 40f + Random.nextFloat() * 20,
                            status = if (Random.nextFloat() > 0.1) "Running" else "Error"
                        )
                    },
                    imu = ImuData(
                        roll = Random.nextFloat() * 5,
                        pitch = Random.nextFloat() * 5,
                        yaw = Random.nextFloat() * 360
                    )
                )
                delay(1000)
            }
        }
    }
}

// Property Data Model
data class PropertyItem(
    val key: String,
    val value: String,
    val description: String
)

class PropertyViewModel : ViewModel() {
    private val _properties = MutableStateFlow<List<PropertyItem>>(emptyList())
    val properties = _properties.asStateFlow()

    init {
        _properties.value = (1..10).map { 
            PropertyItem(
                key = "Prop_$it",
                value = "Value_$it",
                description = "Description for property $it"
            )
        }
    }
}
