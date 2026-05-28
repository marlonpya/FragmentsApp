package com.android.fragmentsapp.ui.foods

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.android.fragmentsapp.R
import com.android.fragmentsapp.databinding.FragmentFoodsBinding
import com.android.fragmentsapp.utils.SampleData

class FoodsFragment : Fragment() {

    private var _binding: FragmentFoodsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFoodsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val foods = SampleData.foods

        // Bind data to cards
        binding.tvName1.text = foods[0].name
        binding.tvDescription1.text = foods[0].description

        binding.tvName2.text = foods[1].name
        binding.tvDescription2.text = foods[1].description

        binding.tvName3.text = foods[2].name
        binding.tvDescription3.text = foods[2].description

        // Navigate to detail screen
        binding.cardFood1.setOnClickListener { navigateToDetail(foods[0]) }
        binding.cardFood2.setOnClickListener { navigateToDetail(foods[1]) }
        binding.cardFood3.setOnClickListener { navigateToDetail(foods[2]) }
    }

    private fun navigateToDetail(food: com.android.fragmentsapp.model.Food) {
        val args = bundleOf(
            "foodName" to food.name,
            "foodDescription" to food.description
        )
        findNavController().navigate(
            R.id.action_foodsFragment_to_detailFoodFragment,
            args
        )
    }

    // Avoid memory leaks in Fragment ViewBinding
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
