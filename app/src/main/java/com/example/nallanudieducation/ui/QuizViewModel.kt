package com.example.nallanudieducation.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nallanudieducation.data.TechnicalTerm
import com.example.nallanudieducation.data.TermRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

data class QuizQuestion(
    val term: TechnicalTerm,
    val options: List<String>,
    val correctAnswer: String
)

sealed class QuizState {
    object Loading : QuizState()
    data class Active(val questions: List<QuizQuestion>, val currentIndex: Int, val score: Int) : QuizState()
    data class Finished(val total: Int, val score: Int) : QuizState()
}

class QuizViewModel(private val repository: TermRepository) : ViewModel() {
    private val _state = MutableStateFlow<QuizState>(QuizState.Loading)
    val state = _state.asStateFlow()

    fun startQuiz() {
        viewModelScope.launch {
            val allTerms = repository.allTerms.first()
            if (allTerms.size < 4) {
                // Not enough terms to make a quiz
                return@launch
            }

            val quizQuestions = allTerms.shuffled().take(5).map { term ->
                val otherMeanings = allTerms.filter { it.id != term.id }
                    .shuffled()
                    .take(3)
                    .map { it.kannadaMeaning }
                
                QuizQuestion(
                    term = term,
                    options = (otherMeanings + term.kannadaMeaning).shuffled(),
                    correctAnswer = term.kannadaMeaning
                )
            }

            _state.value = QuizState.Active(quizQuestions, 0, 0)
        }
    }

    fun submitAnswer(answer: String) {
        val currentState = _state.value
        if (currentState is QuizState.Active) {
            val isCorrect = answer == currentState.questions[currentState.currentIndex].correctAnswer
            val newScore = if (isCorrect) currentState.score + 1 else currentState.score
            val nextIndex = currentState.currentIndex + 1

            if (nextIndex < currentState.questions.size) {
                _state.value = currentState.copy(currentIndex = nextIndex, score = newScore)
            } else {
                _state.value = QuizState.Finished(currentState.questions.size, newScore)
            }
        }
    }
}
