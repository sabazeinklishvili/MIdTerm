package com.example.midterm

data class FinanceModel(
    val salary: Double,
    val rent: Double,
    val food: Double,
    val totalExpenses: Double,
    val remainingBalance: Double,
    val savingsPercent: Int,
    val savingsAmount: Double,
    val isDeficit: Boolean
)
