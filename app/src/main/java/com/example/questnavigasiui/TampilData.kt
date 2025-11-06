package com.example.questnavigasiui

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TampilData(
    onBackBtnClick: ()-> Unit
){
    val items = listOf(
        pair(stringResource(id = R.string.nama_lengkap),"Contoh Nama"),
        pair(stringResource(id = R.string.jenis_kelamin),"Lainnya"),
        pair(stringResource(id = "ALAMAT"),"Yogyakarta")
    )

}


