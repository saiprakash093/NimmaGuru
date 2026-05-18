package com.mindmatrix.nimmaguru.di

import android.content.Context
import androidx.room.Room
import com.mindmatrix.nimmaguru.data.NimmaGuruDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NimmaGuruDatabase =
        Room.databaseBuilder(context, NimmaGuruDatabase::class.java, "nimma_guru_database").build()

    @Provides fun provideGuruDao(database: NimmaGuruDatabase) = database.guruDao()
    @Provides fun provideSkillDao(database: NimmaGuruDatabase) = database.skillDao()
    @Provides fun provideClassDao(database: NimmaGuruDatabase) = database.classDao()
    @Provides fun provideStudentDao(database: NimmaGuruDatabase) = database.studentDao()
    @Provides fun provideEnrollmentDao(database: NimmaGuruDatabase) = database.enrollmentDao()
    @Provides fun provideAppreciationDao(database: NimmaGuruDatabase) = database.appreciationDao()
    @Provides fun provideVillageDao(database: NimmaGuruDatabase) = database.villageDao()
}
