package com.example.iris.feature.flashlight.viewmodel

import androidx.lifecycle.ViewModel
import com.example.iris.feature.flashlight.FlashlightController
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class FlashlightViewModel @Inject constructor(
    private val flashlightController: FlashlightController
) : ViewModel() {

    private val _isFlashlightOn = MutableStateFlow(flashlightController.isFlashlightOn)
    val isFlashlightOn: StateFlow<Boolean> = _isFlashlightOn.asStateFlow()

    fun toggleFlashlight() {
        flashlightController.toggleFlashlight()
        _isFlashlightOn.value = flashlightController.isFlashlightOn
    }
}
