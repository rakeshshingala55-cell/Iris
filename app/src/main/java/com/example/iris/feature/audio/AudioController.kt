package com.example.iris.feature.audio

import android.content.Context
import android.media.AudioManager
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AudioController @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    fun getMediaVolume(): Int = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC)

    fun setMediaVolume(volume: Int) {
        audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, volume, 0)
    }

    fun getRingVolume(): Int = audioManager.getStreamVolume(AudioManager.STREAM_RING)

    fun setRingVolume(volume: Int) {
        audioManager.setStreamVolume(AudioManager.STREAM_RING, volume, 0)
    }

    fun getAlarmVolume(): Int = audioManager.getStreamVolume(AudioManager.STREAM_ALARM)

    fun setAlarmVolume(volume: Int) {
        audioManager.setStreamVolume(AudioManager.STREAM_ALARM, volume, 0)
    }

    fun getNotificationVolume(): Int = audioManager.getStreamVolume(AudioManager.STREAM_NOTIFICATION)

    fun setNotificationVolume(volume: Int) {
        audioManager.setStreamVolume(AudioManager.STREAM_NOTIFICATION, volume, 0)
    }
}
