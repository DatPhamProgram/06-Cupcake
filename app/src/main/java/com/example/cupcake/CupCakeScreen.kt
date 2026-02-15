package com.example.cupcake

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cupcake.data.DataSource
import com.example.cupcake.ui.OrderViewModel
import com.example.cupcake.ui.SelectOptionScreen
import com.example.cupcake.ui.StartOrderScreen
import com.example.cupcake.ui.SummaryScreen

@Composable
fun CupcakeApp(
    viewModel: OrderViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
){

    Scaffold(

    ) { innerPadding ->
        val uiState by viewModel.orderUiState.collectAsState()

        NavHost(
            navController = navController,
            startDestination = CupCakeScreen.Start.name,
            modifier = Modifier.padding(innerPadding)
        ) {

            composable(CupCakeScreen.Start.name){
                StartOrderScreen(
                    qualityOrders = DataSource.quantityOptions,
                    onNextClickOrder = {
                        viewModel.setQuantity(it)
                        navController.navigate(CupCakeScreen.Flavor.name)
                    }
                )
            }
            composable(CupCakeScreen.Flavor.name){
                val context = LocalContext.current

                val flavor = DataSource.flavor
                SelectOptionScreen(
                    uiState.price,
                    flavor,
                    {
                        cancelOrderAndNavigationToStart(viewModel,navController)
                    },
                    {
                        navController.navigate(CupCakeScreen.Pickup.name)
                    },
                    onSelectionChanged = { item ->
                        viewModel.setFlavor(item)
                    }
                )

            }
            composable(CupCakeScreen.Pickup.name){
                SelectOptionScreen(uiState.price,
                    uiState.pickupOptions,
                    {
                        cancelOrderAndNavigationToStart(viewModel, navController)
                    },
                    {
                        navController.navigate(CupCakeScreen.Summary.name)
                    },
                    onSelectionChanged = {
                        viewModel.setPickupDate(it)
                    }

                )

            }
            composable(CupCakeScreen.Summary.name) {
                SummaryScreen(uiState.price,
                    uiState.quantity,
                    uiState.flavor,
                    uiState.date,
                     onSendOrder = {

                     },
                     onCancel = {
                        cancelOrderAndNavigationToStart(viewModel, navController)
                     }
                )
            }
        }
    }
}

private fun cancelOrderAndNavigationToStart(
    viewModel: OrderViewModel,
    navController: NavController
) {
    navController.popBackStack(CupCakeScreen.Start.name,false)

}

@Preview(showBackground = true)
@Composable
fun previewCupcakeApp(){
    CupcakeApp()
}

enum class CupCakeScreen() {
    Start,
    Flavor,
    Pickup,
    Summary
}