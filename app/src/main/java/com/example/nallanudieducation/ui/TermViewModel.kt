package com.example.nallanudieducation.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.nallanudieducation.data.AppDatabase
import com.example.nallanudieducation.data.TechnicalTerm
import com.example.nallanudieducation.data.TermRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class TermViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: TermRepository
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedSubject = MutableStateFlow<String?>(null)
    val selectedSubject = _selectedSubject.asStateFlow()

    val terms: StateFlow<List<TechnicalTerm>>

    val wordOfTheDay: StateFlow<TechnicalTerm?>

    val favoriteTerms: StateFlow<List<TechnicalTerm>>

    init {
        val dao = AppDatabase.getDatabase(application).technicalTermDao()
        repository = TermRepository(dao)

        favoriteTerms = repository.favoriteTerms.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        // Basic check to pre-populate if empty (simplified for this task)
        viewModelScope.launch {
            repository.prePopulateDatabase()
        }

        wordOfTheDay = repository.wordOfTheDay.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

        terms = _searchQuery.flatMapLatest { query ->
            if (query.isEmpty()) {
                _selectedSubject.flatMapLatest { subject ->
                    if (subject == null) {
                        repository.allTerms
                    } else {
                        repository.getTermsBySubject(subject)
                    }
                }
            } else {
                repository.searchTerms(query)
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun onSubjectSelected(subject: String?) {
        _selectedSubject.value = if (_selectedSubject.value == subject) null else subject
    }

    fun toggleFavorite(term: TechnicalTerm) {
        viewModelScope.launch {
            repository.updateTerm(term.copy(isFavorite = !term.isFavorite))
        }
    }
}
