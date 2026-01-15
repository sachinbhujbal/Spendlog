package com.example.spendlog.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.spendlog.R
import com.example.spendlog.Utils
import com.example.spendlog.data.ExpenseDataBase
import com.example.spendlog.data.dao.ExpenseDao
import com.example.spendlog.data.model.ExpenseEntity


class HomeViewModel(dao: ExpenseDao): ViewModel(){

    val expense=dao.getAllExpenses()

    fun getBalance(list: List<ExpenseEntity>): String {
        var balance = 0.0
        for (expense in list) {
            if (expense.type == "Income") {
                balance += expense.amount
            } else {
                balance -= expense.amount
            }
        }
        return Utils.formatToDecimalValue(balance)
    }


    fun getTotalExpense(list: List<ExpenseEntity>): String {
        var total = 0.0
        for (expense in list) {
            if (expense.type != "Income") {
                total += expense.amount
            }
        }

        return Utils.formatToDecimalValue(total)
    }

    fun getTotalIncome(list: List<ExpenseEntity>): String {
        var totalIncome = 0.0
        for (expense in list) {
            if (expense.type == "Income") {
                totalIncome += expense.amount
            }
        }
        return Utils.formatToDecimalValue(totalIncome)
    }

    fun getItemIcon(item: ExpenseEntity): Int {
        if(item.category=="Paypal"){
            return R.drawable.ic_paypal
        }
        else if(item.category=="Netflix"){
            return R.drawable.ic_netflix
        }
        else if(item.category=="Starbuks"){
            return R.drawable.ic_starbucks
        }
        return R.drawable.ic_upwork
    }
}

class HomeViewModelFactory(private val context: Context): ViewModelProvider.Factory{
    override fun <T: ViewModel> create(modelClass: Class<T>): T{
        if(modelClass.isAssignableFrom(HomeViewModel::class.java)){
            val dao= ExpenseDataBase.getDatabase(context).expenseDao()
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
