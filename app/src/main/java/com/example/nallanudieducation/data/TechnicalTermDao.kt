package com.example.nallanudieducation.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TechnicalTermDao {
    @Query("SELECT * FROM technical_terms ORDER BY englishTerm ASC")
    fun getAllTerms(): Flow<List<TechnicalTerm>>

    @Query("SELECT * FROM technical_terms WHERE subject = :subject ORDER BY englishTerm ASC")
    fun getTermsBySubject(subject: String): Flow<List<TechnicalTerm>>

    @Query("SELECT * FROM technical_terms WHERE englishTerm LIKE :searchQuery || '%' OR kannadaMeaning LIKE :searchQuery || '%'")
    fun searchTerms(searchQuery: String): Flow<List<TechnicalTerm>>

    @Query("SELECT * FROM technical_terms WHERE isFavorite = 1")
    fun getFavoriteTerms(): Flow<List<TechnicalTerm>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(terms: List<TechnicalTerm>): List<Long>

    @Update
    suspend fun updateTerm(term: TechnicalTerm): Int

    @Query("SELECT * FROM technical_terms ORDER BY RANDOM() LIMIT 1")
    fun getWordOfTheDay(): Flow<List<TechnicalTerm>>
}
