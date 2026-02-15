package com.example.cupcake.ui

import android.icu.util.Calendar
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.cupcake.data.OrderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Locale

/** Price for a single cupcake */
private const val PRICE_PER_CUPCAKE = 2.00

/** Additional cost for same day pickup of an order */
private const val PRICE_FOR_SAME_DAY_PICKUP = 3.00

class OrderViewModel : ViewModel() {

    private val _orderUiState = MutableStateFlow(OrderUiState(pickupOptions = pickupOptions()))
    var orderUiState : StateFlow<OrderUiState> = _orderUiState.asStateFlow()

    fun setQuantity(quantity: Int) {
        _orderUiState.update { currentState ->
            currentState.copy(
                quantity = quantity,
                price = calculatePrice(quantity = quantity))
        }
    }

    fun setFlavor(flavor: String) {
        _orderUiState.update { currentState ->
            currentState.copy(
                flavor = flavor
            )
        }
    }

    fun setPickupDate(pickupDate: String) {
        _orderUiState.update { currentState ->
            currentState.copy(
                date = pickupDate
            )
        }
    }

    private fun pickupOptions(): List<String>{
        val dateOptions = mutableListOf<String>()
        val formatter = SimpleDateFormat("E MMM d", Locale.getDefault())
        val calendar = Calendar.getInstance()

        repeat(4) {
            dateOptions.add(formatter.format(calendar.time))
            calendar.add(Calendar.DATE, 1)
        }

        return dateOptions
    }

    private fun calculatePrice(
        quantity: Int  = _orderUiState.value.quantity,
        pickupDate: String = _orderUiState.value.date
    ) : String{
        var calculatedPrice = quantity * PRICE_PER_CUPCAKE

        if(pickupOptions()[0] == pickupDate) {
            calculatedPrice += PRICE_FOR_SAME_DAY_PICKUP
        }

        val formattedPrice = NumberFormat.getCurrencyInstance().format(calculatedPrice)

        return formattedPrice
    }
}