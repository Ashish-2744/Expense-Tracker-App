package com.example.expensetracker

/**
 * Data class representing a single transaction.
 */
data class Transaction(
    val id: Int,
    val description: String,
    val amount: Double,
    val type: String // "Income" or "Expense"
)
