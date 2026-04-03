package com.abdallahyasser.leveling.peresentation

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abdallahyasser.leveling.domain.model.Item
import com.abdallahyasser.leveling.domain.uc.GetAllItemsUC
import kotlinx.coroutines.launch

class HomeViewMode(val getAllItemsUC: GetAllItemsUC): ViewModel() {

    val items= mutableStateOf(emptyList<Item>())


    init {
        viewModelScope.launch {
           items.value= getAllItemsUC()
        }
    }
}