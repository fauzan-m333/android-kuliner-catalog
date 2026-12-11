package com.example.katalogkuliner.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.katalogkuliner.R
import com.example.katalogkuliner.activity.MainActivity
import com.example.katalogkuliner.adapter.MenuAdapter
import com.example.katalogkuliner.databinding.FragmentHomeBinding
import com.example.katalogkuliner.model.MenuData

class HomeFragment : Fragment(R.layout.fragment_home) {
    private var binding: FragmentHomeBinding? = null
    private var isGrid = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val b = FragmentHomeBinding.bind(view)
        binding = b
        isGrid = savedInstanceState?.getBoolean("grid", isGrid) ?: isGrid
        b.recyclerMenu.adapter = MenuAdapter(MenuData.items) { item ->
            (requireActivity() as MainActivity).openDetail(item)
        }
        applyLayout()
        b.toggleLayout.setOnClickListener {
            isGrid = !isGrid
            applyLayout()
        }
    }

    private fun applyLayout() {
        val b = binding ?: return
        b.recyclerMenu.layoutManager = if (isGrid)
            GridLayoutManager(requireContext(), 2)
        else LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        b.toggleLayout.setText(if (isGrid) R.string.show_list else R.string.show_grid)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("grid", isGrid)
    }

    override fun onDestroyView() {
        binding?.recyclerMenu?.adapter = null
        binding = null
        super.onDestroyView()
    }
}
