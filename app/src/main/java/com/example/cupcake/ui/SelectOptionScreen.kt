package com.example.cupcake.ui

import android.R.attr.bottom
import android.R.attr.onClick
import android.R.attr.top
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.InspectableModifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cupcake.R
import com.example.cupcake.data.DataSource
import kotlinx.coroutines.selects.select

@Composable
fun SelectOptionScreen (
    subtotal: String,
    options: List<String>,
    onCancelClick: () -> Unit,
    onNextClick: () -> Unit,
    onSelectionChanged: (String) -> Unit
) {
//    val flavor = DataSource.flavor
    var selected by remember { mutableStateOf("") }
    Column(

        modifier = Modifier.fillMaxSize()
    ) {
        options.forEach { value->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 8.dp)
            ) {
                RadioButton(
                    selected = selected == value,
                    onClick = {
                        selected = value
                        onSelectionChanged(value)
                    }
                )
                Text("$value ")
            }
        }

        Divider(
            thickness = dimensionResource(R.dimen.thickness_divider),
            modifier = Modifier.padding(bottom = dimensionResource(R.dimen.padding_medium))
        )

        Row(
           modifier = Modifier.fillMaxWidth(),
           Arrangement.End
        ) {
            Text(
                text = stringResource(R.string.subtotal_price,subtotal),
                fontSize = 20.sp,
                modifier = Modifier.padding(end =10.dp)
                )
        }

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().align(Alignment.BottomCenter).padding(16.dp),
                horizontalArrangement = Arrangement.End
            ) {
                Button(
                    onClick = {onCancelClick()},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier.weight(1F).padding(10.dp)
                ) {
                    Text(stringResource(R.string.cancel))
                }
                Button(
                    onClick = {onNextClick()},
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier.weight(1F).padding(10.dp)
                ) {
                    Text(stringResource(R.string.next))
                }
            }
        }

    }
}

@Composable
@Preview (showBackground = true)
fun previewSelectOptionScreen() {
    SelectOptionScreen("299.85",listOf("Option 1", "Option 2", "Option 3", "Option 4"),{},{},{})
}