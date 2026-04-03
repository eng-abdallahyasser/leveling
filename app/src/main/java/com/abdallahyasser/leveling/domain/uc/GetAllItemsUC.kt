package com.abdallahyasser.leveling.domain.uc

import com.abdallahyasser.leveling.domain.model.Item
import com.abdallahyasser.leveling.domain.repo.ItemsRepoInter

class GetAllItemsUC(val itemsRepoInter: ItemsRepoInter) {

    suspend operator fun invoke(): List<Item>{
        return itemsRepoInter.getAllItems()
    }
}