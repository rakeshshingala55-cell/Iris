package com.example.iris.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [AppSetting::class], version = 1, exportSchema = false)
abstract class IrisDatabase : RoomDatabase() {
    abstract val appSettingDao: AppSettingDao
}
