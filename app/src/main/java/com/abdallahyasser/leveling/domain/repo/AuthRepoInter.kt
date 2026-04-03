package com.abdallahyasser.leveling.domain.repo

import com.abdallahyasser.leveling.domain.model.UserData

interface AuthRepoInter {

    suspend fun login(userData: UserData): Boolean

}