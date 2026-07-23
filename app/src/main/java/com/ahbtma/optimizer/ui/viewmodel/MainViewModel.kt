package com.ahbtma.optimizer.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.ahbtma.optimizer.data.model.DeviceStats
import com.ahbtma.optimizer.utils.DeviceUtils
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val _deviceStats = MutableLiveData<DeviceStats>()
    val deviceStats: LiveData<DeviceStats> = _deviceStats

    private val _isOptimizing = MutableLiveData<Boolean>()
    val isOptimizing: LiveData<Boolean> = _isOptimizing

    private val _optimizationProgress = MutableLiveData<Int>()
    val optimizationProgress: LiveData<Int> = _optimizationProgress

    init {
        refreshDeviceStats()
    }

    fun refreshDeviceStats() {
        viewModelScope.launch {
            val stats = DeviceUtils.getDeviceStats(getApplication())
            _deviceStats.postValue(stats)
        }
    }

    fun startOptimization() {
        viewModelScope.launch {
            _isOptimizing.postValue(true)
            _optimizationProgress.postValue(0)

            // Simulate optimization process
            for (i in 0..100 step 10) {
                _optimizationProgress.postValue(i)
                kotlinx.coroutines.delay(200)
            }

            _isOptimizing.postValue(false)
            refreshDeviceStats()
        }
    }
}
