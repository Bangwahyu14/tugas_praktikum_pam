package com.example.formulirpendaftaran

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FormulirPendaftaranScreen(modifier: Modifier = Modifier){
    var nama by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var jenisKelamin by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }

    var submittedNama by remember { mutableStateOf("") }
    var submittedAlamat by remember { mutableStateOf("") }
    var submittedJenis by remember { mutableStateOf("") }
    var submittedStatus by remember { mutableStateOf("") }

    val genderOptions = listOf(
        stringResource(R.string.laki_laki),
        stringResource(R.string.perempuan)
    )
    val statusOptions = listOf(
        stringResource(R.string.janda),
        stringResource(R.string.lajang),
        stringResource(R.string.duda)
    )
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = stringResource(R.string.form_title),
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 26.sp
            ),
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text(stringResource(R.string.hint_nama)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(0.9f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.jenis_kelamin),
            fontWeight = FontWeight.Medium,
            modifier = Modifier.align(Alignment.Start)
        )
        genderOptions.forEach { option ->
            Row(
                modifier = Modifier
                    .selectable(
                        selected = jenisKelamin == option,
                        onClick = { jenisKelamin = option }
                    )
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = jenisKelamin == option,
                    onClick = { jenisKelamin = option }
                )
                Text(option)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(R.string.status_perkawinan),
            fontWeight = FontWeight.Medium,
            modifier = Modifier.align(Alignment.Start)
        )
        statusOptions.forEach { option ->
            Row(
                modifier = Modifier
                    .selectable(
                        selected = status == option,
                        onClick = { status = option }
                    )
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = status == option,
                    onClick = { status = option }
                )
                Text(option)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = alamat,
            onValueChange = { alamat = it },
            label = { Text(stringResource(R.string.alamat)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(0.9f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                submittedNama = nama
                submittedAlamat = alamat
                submittedJenis = jenisKelamin
                submittedStatus = status
            },
            enabled = nama.isNotEmpty() && alamat.isNotEmpty() && jenisKelamin.isNotEmpty() && status.isNotEmpty(),
            modifier = Modifier.fillMaxWidth(0.6f)
        ) {
            Text(text = stringResource(R.string.submit))
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (submittedNama.isNotEmpty()) {
            ElevatedCard(
                elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Black),
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(140.dp)
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "Nama   : $submittedNama",
                        color = Color.White
                    )
                    Text(
                        text = "Gender : $submittedJenis",
                        color = Color.White
                    )
                    Text(
                        text = "Status : $submittedStatus",
                        color = Color.White
                    )
                    Text(
                        text = "Alamat : $submittedAlamat",
                        color = Color.White
                    )
                }
            }
        }
    }
}

