package com.example.midterm

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import java.text.DecimalFormat

class AnalyticsFragment : Fragment(R.layout.fragment_analytics) {

    private val formatter = DecimalFormat("#,##0.00")

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dgLiIncomeTv = view.findViewById<TextView>(R.id.dg_li_tv_income_result)
        val dgLiExpensesTv = view.findViewById<TextView>(R.id.dg_li_tv_expenses_result)
        val dgLiFinalTv = view.findViewById<TextView>(R.id.dg_li_tv_final_result)
        val dgLiKTv = view.findViewById<TextView>(R.id.dg_li_tv_k)

        val birthDay = 18 // აქ ჩაწერე შენი დაბადების რიცხვი

        val wealthManager = WealthManager(
            nameLength = 6,
            surnameLength = 12,
            birthDay = birthDay
        )

        dgLiKTv.text = "K coefficient: ${formatter.format(wealthManager.calculateK())}"

        parentFragmentManager.setFragmentResultListener(
            "dg_li_wealth_result",
            viewLifecycleOwner
        ) { _, bundle ->

            val income = bundle.getDouble("dg_li_income")
            val expenses = bundle.getDouble("dg_li_expenses")
            val finalSavings = wealthManager.calculateFinalSavings(income, expenses)

            dgLiIncomeTv.text = "Income: ${formatter.format(income)} ₾"
            dgLiExpensesTv.text = "Expenses: ${formatter.format(expenses)} ₾"
            dgLiFinalTv.text = "Final Savings: ${formatter.format(finalSavings)} ₾"
        }
    }
}