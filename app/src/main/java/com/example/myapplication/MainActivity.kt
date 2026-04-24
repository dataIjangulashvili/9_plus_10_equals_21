package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.example.myapplication.databinding.DjLiActivityMainBinding
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    private lateinit var dj_li_binding: DjLiActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dj_li_binding = DjLiActivityMainBinding.inflate(layoutInflater)
        setContentView(dj_li_binding.root)
0
        val dj_li_view_pager = dj_li_binding.djLiViewPager
        val dj_li_tab_layout = dj_li_binding.djLiTabLayout

        dj_li_view_pager.adapter = object : FragmentStateAdapter(this) {
            override fun getItemCount(): Int = 3
            override fun createFragment(position: Int): Fragment {
                return when (position) {
                    0 -> InputFragment()
                    1 -> AnalyticsFragment()
                    else -> ProfileFragment()
                }
            }
        }
        
        dj_li_view_pager.orientation = ViewPager2.ORIENTATION_VERTICAL

        TabLayoutMediator(dj_li_tab_layout, dj_li_view_pager) { tab, position ->
            tab.text = when (position) {
                0 -> "Input"
                1 -> "Analytics"
                else -> "Profile"
            }
        }.attach()
    }
}