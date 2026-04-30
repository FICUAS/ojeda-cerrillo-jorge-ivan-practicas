package com.fic.mobile_app_base_compose.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import com.fic.mobile_app_base_compose.R
import com.fic.mobile_app_base_compose.ui.theme.MobileappbasecomposeTheme

@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(id = R.dimen.padding_large)),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = stringResource(id = R.string.home_title),
            fontSize = 32.sp,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(
            modifier = Modifier.height(
                dimensionResource(id = R.dimen.spacing_medium)
            )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = stringResource(id = R.string.home_icon_desc),
                modifier = Modifier.size(
                    dimensionResource(id = R.dimen.icon_size)
                )
            )

            Text(
                text = stringResource(id = R.string.home_description),
                modifier = Modifier.padding(
                    start = dimensionResource(id = R.dimen.spacing_small)
                )
            )
        }

        Spacer(
            modifier = Modifier.height(
                dimensionResource(id = R.dimen.spacing_large)
            )
        )
        InfoField(
            label = "Correo",
            value = "JorgeIvan@gmail.com"
        )

        InfoField(
            label = "Telefono",
            value = "6676272508"
        )

        InfoField(
            label = "Ubicacion",
            value = "Culiacan"
        )

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(id = R.string.home_button)
            )
        }
    }
}

@Composable
fun InfoField(label: String, value: String) {
    Column(
        modifier = Modifier.padding(vertical = 4.dp)
    ) {

        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    MobileappbasecomposeTheme {
        HomeScreen()
    }
}