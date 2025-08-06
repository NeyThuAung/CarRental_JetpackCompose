package com.ntacoding.carrental_jetpackcompose

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ntacoding.carrental_jetpackcompose.data.luxuriousCars

@Composable
fun CarList(
    modifier: Modifier = Modifier,
    paddingValues: PaddingValues
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(
            top = paddingValues.calculateTopPadding() + 8.dp,
            bottom = 110.dp
        )
    ) {
        itemsIndexed(luxuriousCars){ index, item ->
            CarItem(
                modifier = Modifier
                    .fillMaxWidth(),
                car = item
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}