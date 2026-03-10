package com.example.flashcardsapplication.di

import android.content.Context
import androidx.room.Room
import com.example.flashcardsapplication.data.database.FlashcardDao
import com.example.flashcardsapplication.data.database.FlashcardDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FlashcardDatabase {
        return Room.databaseBuilder(
            context,
            FlashcardDatabase::class.java,
            "flashcard_db"
        ).build()
    }

    @Provides
    fun provideFlashcardDao(database: FlashcardDatabase): FlashcardDao {
        return database.flashcardDao()
    }
}
