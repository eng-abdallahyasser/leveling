package com.abdallahyasser.leveling.domain.repo

import com.abdallahyasser.leveling.domain.model.Item

interface ItemsRepoInter {
    suspend fun getAllItems(): List<Item>
}