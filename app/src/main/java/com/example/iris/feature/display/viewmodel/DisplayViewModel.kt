package com.example.iris.feature.display.viewmodel

import androidx.lifecycle.ViewModel
import com.example.iris.feature.display.DisplayController
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DisplayViewModel @Inject constructor(
    private val displayController: DisplayController
) : ViewModel() {

    fun openDisplaySettings() {
        displayController.openDisplaySettings()
    }
}
