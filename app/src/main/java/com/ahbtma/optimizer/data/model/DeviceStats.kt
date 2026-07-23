package com.ahbtma.optimizer.data.model

data class DeviceStats(
    val totalMemory: Long = 0,
    val availableMemory: Long = 0,
    val usedMemory: Long = 0,
    val batteryLevel: Int = 0,
    val batteryHealth: Int = 0,
    val isCharging: Boolean = false,
    val totalStorage: Long = 0,
    val availableStorage: Long = 0,
    val usedStorage: Long = 0,
    val temperature: Float = 0f,
    val cpuUsage: Float = 0f
)
