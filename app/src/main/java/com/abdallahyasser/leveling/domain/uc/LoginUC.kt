package com.abdallahyasser.leveling.domain.uc

import com.abdallahyasser.leveling.domain.model.UserData
import com.abdallahyasser.leveling.domain.repo.AuthRepoInter

class LoginUC(val authRepoInter: AuthRepoInter) {

    suspend operator fun invoke(userData: UserData) : Boolean{
        return authRepoInter.login(userData)
    }
}