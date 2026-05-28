package com.android.fragmentsapp.utils

import com.android.fragmentsapp.model.Food
import com.android.fragmentsapp.model.Movie

object SampleData {

    val movies = listOf(
        Movie(title = "Batman", description = "DC movie about the dark knight of Gotham City."),
        Movie(title = "Spider-Man", description = "Marvel movie about a young hero with spider powers."),
        Movie(title = "Inception", description = "Sci-fi thriller about dreams within dreams.")
    )

    val foods = listOf(
        Food(name = "Pizza", description = "Italian classic with tomato sauce and mozzarella."),
        Food(name = "Sushi", description = "Japanese delicacy with fresh fish and rice."),
        Food(name = "Tacos", description = "Mexican street food with tortilla and fillings.")
    )
}
