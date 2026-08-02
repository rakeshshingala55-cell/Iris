package com.example.iris.feature.deviceinfo.viewmodel

import androidx.lifecycle.ViewModel
import com.example.iris.feature.deviceinfo.DeviceInfoController
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class DeviceInfoViewModel @Inject constructor(
    private val deviceInfoController: DeviceInfoController
) : ViewModel() {

    private val _batteryPercentage = MutableStateFlow(deviceInfoController.getBatteryPercentage())
    val batteryPercentage: StateFlow<Int> = _batteryPercentage.asStateFlow()

    private val _androidVersion = MutableStateFlow(deviceInfoController.getAndroidVersion())
    val androidVersion: StateFlow<String> = _androidVersion.asStateFlow()

    private val _deviceModel = MutableStateFlow(deviceInfoController.getDeviceModel())
    val deviceModel: StateFlow<String> = _deviceModel.asStateFlow()

    fun refreshBattery() {
        _batteryPercentage.value = deviceInfoController.getBatteryPercentage()
    }
}
