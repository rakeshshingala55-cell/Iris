package com.example.iris.di

import android.app.Application
import androidx.room.Room
import com.example.iris.data.local.IrisDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideIrisDatabase(app: Application): IrisDatabase {
        return Room.databaseBuilder(
            app,
            IrisDatabase::class.java,
            "iris_db"
        ).build()
    }
}
