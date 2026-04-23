package com.example.midterm

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import java.util.Locale

class ResultFragment : Fragment() {
    private lateinit var resultTextView: TextView
    private lateinit var identityTextView: TextView
    private val financeManager = FinanceManager()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        resultTextView = view.findViewById(R.id.sb_text_result)
        identityTextView = view.findViewById(R.id.sb_text_identity)

        val salary = arguments?.getDouble(ARG_SALARY) ?: 0.0
        val rent = arguments?.getDouble(ARG_RENT) ?: 0.0
        val food = arguments?.getDouble(ARG_FOOD) ?: 0.0

        val model = financeManager.calculate(salary, rent, food)

        val output = String.format(
            Locale.US,
            "Salary: %.2f\nRent: %.2f\nFood: %.2f\nTotal Expenses: %.2f\nRemaining: %.2f\nSavings (17%%): %.2f",
            model.salary,
            model.rent,
            model.food,
            model.totalExpenses,
            model.remainingBalance,
            model.savingsAmount
        )
        resultTextView.text = output

        resultTextView.setTextColor(if (model.isDeficit) Color.RED else Color.GREEN)

        identityTextView.text = "Saba Zeinklishvili, 2004"
    }

    companion object {
        const val ARG_SALARY = "arg_salary"
        const val ARG_RENT = "arg_rent"
        const val ARG_FOOD = "arg_food"
    }
}
