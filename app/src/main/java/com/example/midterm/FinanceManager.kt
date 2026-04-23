package com.example.midterm

class FinanceManager {
    private val fixedSavingsPercent = 17

    fun calculate(salary: Double, rent: Double, food: Double): FinanceModel {
        val totalExpenses = rent + food
        val remaining = salary - totalExpenses
        val savingsAmount = if (remaining > 0) remaining * fixedSavingsPercent / 100.0 else 0.0

        return FinanceModel(
            salary = salary,
            rent = rent,
            food = food,
            totalExpenses = totalExpenses,
            remainingBalance = remaining,
            savingsPercent = fixedSavingsPercent,
            savingsAmount = savingsAmount,
            isDeficit = salary < totalExpenses
        )
    }
}
