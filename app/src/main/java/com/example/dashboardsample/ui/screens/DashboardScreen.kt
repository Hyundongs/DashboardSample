package com.example.dashboardsample.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.dashboardsample.ui.navigation.DashboardTab

@Composable
fun DashboardScreen() {
    var currentTab by remember { mutableStateOf(DashboardTab.DEVICE_INFO) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            DashboardTab.entries.forEach { tab ->
                item(
                    icon = {
                        Icon(
                            imageVector = getIconForTab(tab),
                            contentDescription = tab.label
                        )
                    },
                    label = { Text(tab.label) },
                    selected = currentTab == tab,
                    onClick = { currentTab = tab }
                )
            }
        }
    ) {
        Scaffold { innerPadding ->
            Surface(modifier = Modifier.padding(innerPadding)) {
                when (currentTab) {
                    DashboardTab.DEVICE_INFO -> DeviceInfoScreen()
                    DashboardTab.PROCESS_INFO -> ProcessInfoScreen()
                    DashboardTab.SENSOR_INFO -> SensorInfoScreen()
                    DashboardTab.PROPERTY -> PropertyScreen()
                    DashboardTab.CAMERA -> CameraScreen()
                }
            }
        }
    }
}

private fun getIconForTab(tab: DashboardTab): ImageVector {
    return when (tab) {
        DashboardTab.DEVICE_INFO -> Icons.Default.Info
        DashboardTab.PROCESS_INFO -> Icons.Default.Menu
        DashboardTab.SENSOR_INFO -> Icons.Default.Build
        DashboardTab.PROPERTY -> Icons.Default.Settings
        DashboardTab.CAMERA -> Icons.Default.PlayArrow
    }
}
