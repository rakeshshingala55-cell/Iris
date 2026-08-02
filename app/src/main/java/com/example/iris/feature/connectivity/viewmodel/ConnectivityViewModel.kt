package com.example.iris.feature.connectivity.viewmodel

import androidx.lifecycle.ViewModel
import com.example.iris.feature.connectivity.ConnectivityController
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ConnectivityViewModel @Inject constructor(
    private val connectivityController: ConnectivityController
) : ViewModel() {

    fun openWifiSettings() {
        connectivityController.openWifiSettings()
    }

    fun openBluetoothSettings() {
        connectivityController.openBluetoothSettings()
    }

    fun openNetworkSettings() {
        connectivityController.openNetworkSettings()
    }
}
