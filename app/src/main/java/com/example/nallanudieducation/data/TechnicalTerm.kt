package com.example.nallanudieducation.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "technical_terms")
data class TechnicalTerm(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val englishTerm: String,
    val kannadaMeaning: String,
    val simpleExample: String,
    val subject: String, // e.g., "Science", "Math", "Commerce"
    val isFavorite: Boolean = false
)
