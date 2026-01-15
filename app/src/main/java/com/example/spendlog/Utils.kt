package com.example.spendlog

import android.annotation.SuppressLint
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Utils {

    @SuppressLint("WeekBasedYear")
    fun formatDateToHumanReadableForm(dateInMillis: Long): String{
        val dateFormatter= SimpleDateFormat("DD/MM/YYYY", Locale.getDefault())
        return dateFormatter.format(Date(dateInMillis))
    }

    fun formatToDecimalValue(d: Double): String {
        return String.format("%.2f", d)
    }
}