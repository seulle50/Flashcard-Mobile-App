package com.example.flashcardsapplication.data.repository

import com.example.flashcardsapplication.data.database.FlashcardDao
import com.example.flashcardsapplication.data.model.Category
import com.example.flashcardsapplication.data.model.Flashcard
import com.example.flashcardsapplication.data.model.TestResult
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FlashcardRepository @Inject constructor(
    private val flashcardDao: FlashcardDao
) {
    fun getAllCategories(): Flow<List<Category>> = flashcardDao.getAllCategories()
    suspend fun insertCategory(category: Category): Long = flashcardDao.insertCategory(category)
    suspend fun deleteCategory(category: Category) = flashcardDao.deleteCategory(category)

    fun getFlashcardsByCategory(categoryId: Int): Flow<List<Flashcard>> = 
        flashcardDao.getFlashcardsByCategory(categoryId)
    
    suspend fun getFlashcardById(id: Int): Flashcard? = flashcardDao.getFlashcardById(id)
    
    suspend fun insertFlashcard(flashcard: Flashcard): Long = flashcardDao.insertFlashcard(flashcard)
    suspend fun updateFlashcard(flashcard: Flashcard) = flashcardDao.updateFlashcard(flashcard)
    suspend fun deleteFlashcard(flashcard: Flashcard) = flashcardDao.deleteFlashcard(flashcard)

    fun getAllTestResults(): Flow<List<TestResult>> = flashcardDao.getAllTestResults()
    suspend fun insertTestResult(testResult: TestResult): Long = flashcardDao.insertTestResult(testResult)
}
