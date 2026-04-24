package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.myapplication.databinding.DjLiFragmentProfileBinding

class ProfileFragment : Fragment() {

    private var dj_li_binding_internal: DjLiFragmentProfileBinding? = null
    private val dj_li_binding get() = dj_li_binding_internal!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        dj_li_binding_internal = DjLiFragmentProfileBinding.inflate(inflater, container, false)
        return dj_li_binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        dj_li_binding_internal = null
    }
}