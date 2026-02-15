package com.example.cupcake.ui

import android.content.Context
import android.widget.ImageView
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cupcake.R

@Composable
fun StartOrderScreen(
    qualityOrders: List<Pair<Int, Int>>,
    onNextClickOrder: (Int) -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
       Image(
           painter = painterResource(R.drawable.cupcake),
           contentDescription = "",
           modifier = Modifier
               .height(200.dp)
               .width(200.dp)
       )
        Text(
            text = "Order Cupcakes",
            style = MaterialTheme.typography.headlineSmall,
        )

        Button(
            onClick = { onNextClickOrder(qualityOrders[0].second) },
            modifier = Modifier.width(300.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("One Cupcake")
        }

        Button(
            onClick = { onNextClickOrder(qualityOrders[1].second)},
            modifier = Modifier.width(300.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Six Cupcakes")
        }

        Button(
            onClick = { onNextClickOrder(qualityOrders[2].second)},
            modifier = Modifier.width(300.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Twelve Cupcakes")
        }
    }

}


@Composable
@Preview(showBackground = true)
fun previewStartOrderScreen() {

    StartOrderScreen(listOf(Pair(1,2)),{})
}