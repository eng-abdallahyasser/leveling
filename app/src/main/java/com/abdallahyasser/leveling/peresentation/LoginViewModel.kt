package com.abdallahyasser.leveling.peresentation

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abdallahyasser.leveling.domain.model.UserData
import com.abdallahyasser.leveling.domain.uc.LoginUC
import kotlinx.coroutines.launch

class LoginViewModel(val loginUC: LoginUC): ViewModel() {

    val userName= mutableStateOf("")
    val password= mutableStateOf("")


    fun login(userData: UserData){
        var isLoginCompleted=false
        viewModelScope.launch {
            isLoginCompleted=loginUC(userData)
        }
        if(isLoginCompleted){
            navigateToHome()
        }else{
            userName.value="error"
            userName.value=""
        }
    }

    fun navigateToHome(){

    }

}