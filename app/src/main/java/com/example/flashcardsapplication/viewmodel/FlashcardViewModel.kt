package com.example.flashcardsapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flashcardsapplication.data.model.Category
import com.example.flashcardsapplication.data.model.Flashcard
import com.example.flashcardsapplication.data.model.TestResult
import com.example.flashcardsapplication.data.repository.FlashcardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class FlashcardViewModel @Inject constructor(
    private val repository: FlashcardRepository
) : ViewModel() {

    // Main states
    val categories: StateFlow<List<Category>> = repository.getAllCategories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val testResults: StateFlow<List<TestResult>> = repository.getAllTestResults()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Category-specific flashcards handling
    private val _selectedCategoryId = MutableStateFlow(-1)
    
    val flashcards: StateFlow<List<Flashcard>> = _selectedCategoryId
        .flatMapLatest { id ->
            if (id == -1) flowOf(emptyList())
            else repository.getFlashcardsByCategory(id)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        seedDataIfEmpty()
    }

    private fun seedDataIfEmpty() {
        viewModelScope.launch {
            val currentCategories = repository.getAllCategories().first()
            if (currentCategories.isEmpty()) {
                val progId = repository.insertCategory(Category(name = "Programming", iconName = "Code")).toInt()
                repository.insertCategory(Category(name = "Mathematics", iconName = "Functions"))
                repository.insertCategory(Category(name = "Science", iconName = "Science"))
                
                repository.insertFlashcard(Flashcard(categoryId = progId, question = "What is Kotlin?", answer = "A modern programming language for JVM and Android."))
                repository.insertFlashcard(Flashcard(categoryId = progId, question = "What is Jetpack Compose?", answer = "Android's modern toolkit for building native UI."))
            }
        }
    }

    fun loadFlashcardsByCategory(categoryId: Int) {
        _selectedCategoryId.value = categoryId
    }

    fun addCategory(name: String, iconName: String) {
        viewModelScope.launch {
            repository.insertCategory(Category(name = name, iconName = iconName))
        }
    }

    fun deleteCategory(category: Category) {
        viewModelScope.launch {
            repository.deleteCategory(category)
        }
    }

    fun addFlashcard(categoryId: Int, question: String, answer: String) {
        viewModelScope.launch {
            repository.insertFlashcard(Flashcard(categoryId = categoryId, question = question, answer = answer))
        }
    }

    fun updateFlashcard(flashcard: Flashcard) {
        viewModelScope.launch {
            repository.updateFlashcard(flashcard)
        }
    }

    fun deleteFlashcard(flashcard: Flashcard) {
        viewModelScope.launch {
            repository.deleteFlashcard(flashcard)
        }
    }

    suspend fun getFlashcardById(id: Int): Flashcard? {
        // We use the repository directly for one-shot fetch
        // FlashcardDao already has this query
        return repository.getFlashcardById(id)
    }

    fun saveTestResult(score: Int, total: Int) {
        viewModelScope.launch {
            repository.insertTestResult(TestResult(score = score, totalQuestions = total))
        }
    }
}
