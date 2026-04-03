package com.abdallahyasser.leveling.peresentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel


@Preview(showBackground = true)
@Composable
fun Login(){

    val vm: LoginViewModel= viewModel()

    Column(Modifier.fillMaxSize()) {
        //username or email field
        TextField(
            value = vm.userName.value,
            onValueChange = {
                vm.userName.value=it
            }
        )

        //password field
        TextField(
            value = vm.password.value,
            onValueChange = {
                vm.password.value=it
            }
        )


        Button(onClick = {
            vm.loginUC
        }) {
            Text("login")
        }
    }
}
