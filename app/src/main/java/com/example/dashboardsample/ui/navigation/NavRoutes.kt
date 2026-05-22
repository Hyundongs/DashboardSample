package com.example.dashboardsample.ui.navigation

sealed class Screen(val route: String) {
    object Connect : Screen("connect")
    object Dashboard : Screen("dashboard")
}

enum class DashboardTab(val route: String, val label: String) {
    DEVICE_INFO("device_info", "Device"),
    PROCESS_INFO("process_info", "Process"),
    SENSOR_INFO("sensor_info", "Sensor"),
    PROPERTY("property", "Property"),
    CAMERA("camera", "Camera")
}
