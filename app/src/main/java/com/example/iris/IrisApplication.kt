package com.example.iris

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class IrisApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize any necessary components here
    }
}
