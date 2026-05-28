package com.android.fragmentsapp.ui.movies

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.android.fragmentsapp.R
import com.android.fragmentsapp.databinding.FragmentMoviesBinding
import com.android.fragmentsapp.utils.SampleData

class MoviesFragment : Fragment() {

    private var _binding: FragmentMoviesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoviesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val movies = SampleData.movies

        // Bind data to cards
        binding.tvTitle1.text = movies[0].title
        binding.tvDescription1.text = movies[0].description

        binding.tvTitle2.text = movies[1].title
        binding.tvDescription2.text = movies[1].description

        binding.tvTitle3.text = movies[2].title
        binding.tvDescription3.text = movies[2].description

        // Navigate to detail screen
        binding.cardMovie1.setOnClickListener { navigateToDetail(movies[0]) }
        binding.cardMovie2.setOnClickListener { navigateToDetail(movies[1]) }
        binding.cardMovie3.setOnClickListener { navigateToDetail(movies[2]) }
    }

    private fun navigateToDetail(movie: com.android.fragmentsapp.model.Movie) {
        val args = bundleOf(
            "movieTitle" to movie.title,
            "movieDescription" to movie.description
        )
        findNavController().navigate(
            R.id.action_moviesFragment_to_detailMovieFragment,
            args
        )
    }

    // Avoid memory leaks in Fragment ViewBinding
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
