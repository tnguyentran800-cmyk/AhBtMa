package com.ahbtma.optimizer.data.model

data class AppInfo(
    val packageName: String = "",
    val appName: String = "",
    val version: String = "",
    val size: Long = 0,
    val cacheSize: Long = 0,
    val lastUpdated: Long = 0,
    val isSystemApp: Boolean = false
)
