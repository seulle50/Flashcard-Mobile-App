package com.example.flashcardsapplication.data.model

import androidx.room.Embedded
import androidx.room.Relation

data class CategoryWithCount(
    @Embedded val category: Category,
    @Relation(
        parentColumn = "id",
        entityColumn = "categoryId"
    )
    val flashcards: List<Flashcard>
) {
    val count: Int get() = flashcards.size
}
