package com.example.flashcardsapplication.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.flashcardsapplication.data.model.Category
import com.example.flashcardsapplication.data.model.Flashcard
import com.example.flashcardsapplication.data.model.TestResult

@Database(entities = [Category::class, Flashcard::class, TestResult::class], version = 1, exportSchema = false)
abstract class FlashcardDatabase : RoomDatabase() {
    abstract fun flashcardDao(): FlashcardDao
}
