package com.example.midterm

class WealthManager(
    private val nameLength: Int,
    private val surnameLength: Int,
    private val birthDay: Int
) {

    fun calculateK(): Double {
        return (nameLength + surnameLength).toDouble() / birthDay
    }

    fun calculateFinalSavings(income: Double, expenses: Double): Double {
        return (income - expenses) * calculateK()
    }
}