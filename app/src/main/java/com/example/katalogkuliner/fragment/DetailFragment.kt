package com.example.katalogkuliner.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.katalogkuliner.R
import com.example.katalogkuliner.databinding.FragmentDetailBinding
import com.example.katalogkuliner.model.MenuItem

class DetailFragment : Fragment(R.layout.fragment_detail) {
    companion object {
        private const val NAME = "name"
        private const val DESCRIPTION = "description"
        private const val IMAGE = "image"

        fun newInstance(item: MenuItem) = DetailFragment().apply {
            arguments = Bundle().apply {
                putInt(NAME, item.name)
                putInt(DESCRIPTION, item.description)
                putInt(IMAGE, item.image)
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val b = FragmentDetailBinding.bind(view)
        val args = requireArguments()
        b.detailTitle.setText(args.getInt(NAME))
        b.detailDescription.setText(args.getInt(DESCRIPTION))
        b.detailImage.setImageResource(args.getInt(IMAGE))
        b.detailImage.contentDescription = getString(args.getInt(NAME))
        b.backButton.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}
