package com.example.cupcake.ui

import android.graphics.Paint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.InspectableModifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cupcake.R

@Composable
fun SummaryScreen (
    subTotal: String,
    quantity: Int,
    flavor: String,
    pickupDate: String,
    onSendOrder: () -> Unit,
    onCancel: () -> Unit
) {
    val items = listOf(
        Pair("QUANTITY",quantity.toString() + "cupcakes"),
        Pair("FLAVOR",flavor),
        Pair("PICKUP DATE", pickupDate)
    )
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize().padding(start = 10.dp, end = 10.dp)
    ) {
        items.forEach { item ->
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_small)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = item.first,
                        fontSize = 30.sp,
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(
                        text = item.second,
                        fontSize = 20.sp,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Divider(
                        thickness = dimensionResource(R.dimen.thickness_divider)
                    )
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.End,
            modifier = Modifier.fillMaxWidth()

        ) {
            Text(
                text = "Subtotal "+subTotal,
                fontSize = 20.sp,
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.padding(end = 10.dp)
            )
        }

        Box(
            modifier = Modifier.fillMaxSize()
        ){
            Column(
                modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter)
            ) {
                Button(
                    onClick = { onSendOrder() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(R.string.send)
                    )
                }

                Button(
                    onClick = { onCancel() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.onPrimaryContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = stringResource(R.string.cancel)
                    )
                }
            }

        }
    }
}


@Composable
@Preview(showBackground = true)
fun PreviewSummaryScreen() {
    SummaryScreen("299.99",4,"Chocolate","02/04/2026", {},{})

}