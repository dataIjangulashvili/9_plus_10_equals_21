package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.setFragmentResultListener
import com.example.myapplication.databinding.DjLiFragmentAnalyticsBinding
import java.util.Locale

// WealthManager included here to maintain 4-file limit as requested
class WealthManager {
    // Daviti (6) + Jangulashvili (13) / 7
    private val dj_li_k: Double = (6.0 + 13.0) / 7.0

    fun calculateSavings(income: Double, expenses: Double): Double {
        return (income - expenses) * dj_li_k
    }
}

class AnalyticsFragment : Fragment() {

    private var dj_li_binding_internal: DjLiFragmentAnalyticsBinding? = null
    private val dj_li_binding get() = dj_li_binding_internal!!
    private val dj_li_wealth_manager = WealthManager()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        dj_li_binding_internal = DjLiFragmentAnalyticsBinding.inflate(inflater, container, false)
        return dj_li_binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        parentFragmentManager.setFragmentResultListener("wealthData", viewLifecycleOwner) { _, bundle ->
            val dj_li_income = bundle.getDouble("income")
            val dj_li_expenses = bundle.getDouble("expenses")
            
            val dj_li_savings = dj_li_wealth_manager.calculateSavings(dj_li_income, dj_li_expenses)
            dj_li_binding.djLiTvResult.text = String.format(Locale.US, "$%.2f", dj_li_savings)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        dj_li_binding_internal = null
    }
}