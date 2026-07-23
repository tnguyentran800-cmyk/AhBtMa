package com.ahbtma.optimizer.utils

import android.app.ActivityManager
import android.content.Context
import android.os.Debug
import android.os.Environment
import android.os.StatFs
import com.ahbtma.optimizer.data.model.DeviceStats
import java.io.File

object DeviceUtils {

    fun getDeviceStats(context: Context): DeviceStats {
        val activityManager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memInfo)

        val runtime = Runtime.getRuntime()
        val totalMemory = runtime.totalMemory()
        val usedMemory = totalMemory - runtime.freeMemory()

        val storageStats = getStorageStats()

        return DeviceStats(
            totalMemory = memInfo.totalMemory,
            availableMemory = memInfo.availMem,
            usedMemory = usedMemory,
            totalStorage = storageStats.first,
            availableStorage = storageStats.second,
            usedStorage = storageStats.first - storageStats.second
        )
    }

    private fun getStorageStats(): Pair<Long, Long> {
        return try {
            val path = Environment.getExternalStorageDirectory()
            val stat = StatFs(path.path)
            val total = stat.totalBytes
            val available = stat.availableBytes
            Pair(total, available)
        } catch (e: Exception) {
            Pair(0, 0)
        }
    }

    fun getCacheSize(context: Context): Long {
        var size = 0L
        try {
            size += getCacheSizeRecursive(context.cacheDir)
            size += getCacheSizeRecursive(context.externalCacheDir ?: File(""))
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return size
    }

    private fun getCacheSizeRecursive(dir: File): Long {
        var size = 0L
        try {
            if (dir.isDirectory) {
                dir.listFiles()?.forEach { file ->
                    size += if (file.isDirectory) {
                        getCacheSizeRecursive(file)
                    } else {
                        file.length()
                    }
                }
            } else {
                size = dir.length()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return size
    }

    fun formatBytes(bytes: Long): String {
        return when {
            bytes >= 1_000_000_000 -> String.format("%.2f GB", bytes / 1_000_000_000.0)
            bytes >= 1_000_000 -> String.format("%.2f MB", bytes / 1_000_000.0)
            bytes >= 1_000 -> String.format("%.2f KB", bytes / 1_000.0)
            else -> "$bytes B"
        }
    }

    fun getPercentage(used: Long, total: Long): Int {
        return if (total > 0) ((used * 100) / total).toInt() else 0
    }
}
