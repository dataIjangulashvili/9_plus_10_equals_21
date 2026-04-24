package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResult
import com.example.myapplication.databinding.DjLiFragmentInputBinding

class InputFragment : Fragment() {

    private var dj_li_binding_internal: DjLiFragmentInputBinding? = null
    private val dj_li_binding get() = dj_li_binding_internal!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        dj_li_binding_internal = DjLiFragmentInputBinding.inflate(inflater, container, false)
        return dj_li_binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dj_li_btn_save = dj_li_binding.djLiBtnSave
        val dj_li_et_income = dj_li_binding.djLiEtIncome
        val dj_li_et_expenses = dj_li_binding.djLiEtExpenses

        dj_li_btn_save.setOnClickListener {
            val dj_li_income_str = dj_li_et_income.text.toString()
            val dj_li_expenses_str = dj_li_et_expenses.text.toString()

            var dj_li_is_valid = true
            if (dj_li_income_str.isEmpty()) {
                dj_li_et_income.error = "Enter income"
                dj_li_is_valid = false
            }
            if (dj_li_expenses_str.isEmpty()) {
                dj_li_et_expenses.error = "Enter expenses"
                dj_li_is_valid = false
            }

            if (dj_li_is_valid) {
                val dj_li_income = dj_li_income_str.toDouble()
                val dj_li_expenses = dj_li_expenses_str.toDouble()

                setFragmentResult("wealthData", bundleOf(
                    "income" to dj_li_income,
                    "expenses" to dj_li_expenses
                ))
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        dj_li_binding_internal = null
    }
}