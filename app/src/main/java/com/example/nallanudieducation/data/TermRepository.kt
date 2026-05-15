package com.example.nallanudieducation.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TermRepository(private val technicalTermDao: TechnicalTermDao) {
    val allTerms: Flow<List<TechnicalTerm>> = technicalTermDao.getAllTerms()
    val favoriteTerms: Flow<List<TechnicalTerm>> = technicalTermDao.getFavoriteTerms()
    val wordOfTheDay: Flow<TechnicalTerm?> = technicalTermDao.getWordOfTheDay().map { it.firstOrNull() }

    fun getTermsBySubject(subject: String): Flow<List<TechnicalTerm>> {
        return technicalTermDao.getTermsBySubject(subject)
    }

    fun searchTerms(query: String): Flow<List<TechnicalTerm>> {
        return technicalTermDao.searchTerms(query)
    }

    suspend fun updateTerm(term: TechnicalTerm) {
        technicalTermDao.updateTerm(term)
    }

    suspend fun prePopulateDatabase() {
        val initialTerms = listOf(
            TechnicalTerm(englishTerm = "Gravity", kannadaMeaning = "ಗುರುತ್ವಾಕರ್ಷಣೆ (Gurutvākarṣaṇe)", simpleExample = "Gravity pulls objects to the ground. (ಭೂಮಿಯು ವಸ್ತುಗಳನ್ನು ತನ್ನತ್ತ ಎಳೆಯುವ ಶಕ್ತಿ).", subject = "Science"),
            TechnicalTerm(englishTerm = "Photosynthesis", kannadaMeaning = "ದ್ಯುತಿಸಂಶ್ಲೇಷಣೆ (Dyutisanślēṣaṇe)", simpleExample = "Plants make food using sunlight. (ಸಸ್ಯಗಳು ಸೂರ್ಯನ ಬೆಳಕಿನಿಂದ ಆಹಾರ ತಯಾರಿಸುವ ಕ್ರಿಯೆ).", subject = "Science"),
            TechnicalTerm(englishTerm = "Trigonometry", kannadaMeaning = "ತ್ರಿಕೋನಮಿತಿ (Trikōnamiti)", simpleExample = "Study of triangles. (ತ್ರಿಕೋನಗಳ ಅಳತೆಯ ಬಗ್ಗೆ ಅಧ್ಯಯನ ಮಾಡುವ ಗಣಿತದ ಭಾಗ).", subject = "Math"),
            TechnicalTerm(englishTerm = "Equation", kannadaMeaning = "ಸಮೀಕರಣ (Samīkaraṇa)", simpleExample = "A mathematical statement of equality. (ಎರಡು ಗಣಿತದ ಅಂಶಗಳು ಸಮಾನವಾಗಿರುವುದನ್ನು ತಿಳಿಸುವ ಹೇಳಿಕೆ).", subject = "Math"),
            TechnicalTerm(englishTerm = "Investment", kannadaMeaning = "ಹೂಡಿಕೆ (Hūḍike)", simpleExample = "Putting money into something for profit. (ಲಾಭಕ್ಕಾಗಿ ಹಣವನ್ನು ಒಂದು ಉದ್ಯಮದಲ್ಲಿ ತೊಡಗಿಸುವುದು).", subject = "Commerce"),
            TechnicalTerm(englishTerm = "Assets", kannadaMeaning = "ಆಸ್ತಿಗಳು (Āstigaḷu)", simpleExample = "Things owned by a person or company. (ಒಬ್ಬ ವ್ಯಕ್ತಿ ಅಥವಾ ಕಂಪನಿಯ ಒಡೆತನದಲ್ಲಿರುವ ಮೌಲ್ಯಯುತ ವಸ್ತುಗಳು).", subject = "Commerce")
        )
        // Check if database is empty first to avoid duplicates (simplified)
        technicalTermDao.insertAll(initialTerms)
    }
}
