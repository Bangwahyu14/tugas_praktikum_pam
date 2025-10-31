package com.example.formulirpendaftaran

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

@Composable
fun FormulirPendaftaranScreen(modifier: Modifier = Modifier)
var nama by remember { mutableStateOf("") }
var alamat by remember { mutableStateOf("") }
var jenisKelamin by remember { mutableStateOf("") }
var status by remember { mutableStateOf("") }