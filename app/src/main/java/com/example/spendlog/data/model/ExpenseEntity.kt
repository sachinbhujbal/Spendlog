package com.example.spendlog.data.model


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expense_table")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int?,
    val name: String,
    val amount: Double,
    val date: Long,
    val category: String,
    val type: String
)
