package com.example.aprendendoapi.interf

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.aprendendoapi.data.Pais
import com.example.aprendendoapi.network.RetrofitInstance
import androidx.compose.foundation.lazy.items

@Composable
fun PaisTela(){
    var paises by remember { mutableStateOf<List<Pais>>(emptyList()) }

    LaunchedEffect(Unit) {
        paises = RetrofitInstance.api.getCountries()
    }

    LazyColumn {
        items(paises){
            pais -> 
            Text(text = pais.name.common)
        }
    }
}