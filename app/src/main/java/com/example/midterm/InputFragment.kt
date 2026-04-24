package com.example.midterm

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class InputFragment : Fragment(R.layout.fragment_input) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dgLiIncomeEt = view.findViewById<TextInputEditText>(R.id.dg_li_et_income)
        val dgLiExpensesEt = view.findViewById<TextInputEditText>(R.id.dg_li_et_expenses)
        val dgLiSaveBtn = view.findViewById<MaterialButton>(R.id.dg_li_btn_save)

        dgLiSaveBtn.setOnClickListener {
            val incomeText = dgLiIncomeEt.text.toString().trim()
            val expensesText = dgLiExpensesEt.text.toString().trim()

            if (incomeText.isEmpty()) {
                dgLiIncomeEt.error = "Income is required"
                return@setOnClickListener
            }

            if (expensesText.isEmpty()) {
                dgLiExpensesEt.error = "Expenses are required"
                return@setOnClickListener
            }

            val income = incomeText.toDoubleOrNull()
            val expenses = expensesText.toDoubleOrNull()

            if (income == null || income < 0) {
                dgLiIncomeEt.error = "Enter valid income"
                return@setOnClickListener
            }

            if (expenses == null || expenses < 0) {
                dgLiExpensesEt.error = "Enter valid expenses"
                return@setOnClickListener
            }

            parentFragmentManager.setFragmentResult(
                "dg_li_wealth_result",
                bundleOf(
                    "dg_li_income" to income,
                    "dg_li_expenses" to expenses
                )
            )

            Toast.makeText(requireContext(), "Data saved successfully", Toast.LENGTH_SHORT).show()
        }
    }
}