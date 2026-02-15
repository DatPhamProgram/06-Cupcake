package com.example.cupcake.data

import com.example.cupcake.R

object DataSource {

    val flavor = listOf<String>(
        "Vanilla",
        "Chocolate",
        "Red Velvet",
        "Salted Caramel",
        "Coffee"
    )

    val quantityOptions = listOf(
        Pair(R.string.one_cupcake, 1),
        Pair(R.string.six_cupcakes,6),
        Pair(R.string.twelve_cupcakes,12)
    )
}