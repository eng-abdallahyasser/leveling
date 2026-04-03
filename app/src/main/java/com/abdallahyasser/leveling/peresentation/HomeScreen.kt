package com.abdallahyasser.leveling.peresentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeScreen(){
    val vm: HomeViewMode= viewModel()
    val items=vm.items.value


    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ){
        items(
            count = items.size,
        ){ index ->
            Card {
                Row {
                    Column() {
                        Text(items[index].name)
                        Text(items[index].id.toString())
                        Text(items[index].stock.toString())
                    }
                }
            }
        }
    }
}