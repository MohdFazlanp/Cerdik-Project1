
package com.example.a193251_drnorizal_lab1

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class UserViewModel : ViewModel() {

    private val _userData = MutableStateFlow(UserData())

    val userData: StateFlow<UserData> = _userData.asStateFlow()

    // Update student name
    fun updateUserName(name: String) {
        _userData.value = _userData.value.copy(
            userName = name
        )
    }

    // Update favourite subject
    fun updateSelectedSubject(subject: String) {
        _userData.value = _userData.value.copy(
            selectedSubject = subject
        )
    }

    // Update selected quiz subject
    fun updateSelectedQuizSubject(subject: String) {
        _userData.value = _userData.value.copy(
            selectedQuizSubject = subject
        )
    }

    // Save completed quiz result
    fun addQuizResult(
        subject: String,
        score: Int,
        totalQuestions: Int
    ) {

        val newResult = QuizResult(
            subject = subject,
            score = score,
            totalQuestions = totalQuestions
        )

        _userData.value = _userData.value.copy(
            quizResults = _userData.value.quizResults + newResult
        )
    }
}
