package com.example.myhealth.ui.health.setup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myhealth.R
import com.example.myhealth.core.designsystem.component.MHButton
import com.example.myhealth.core.designsystem.component.MyHealthTopAppBar
import com.example.myhealth.core.designsystem.theme.MyHealthTheme

@Composable
fun HealthSetupScreen(
    modifier: Modifier = Modifier,
    viewModel: HealthSetupViewModel = hiltViewModel(),
) {
    val healthSetupUiState: HealthSetupUiState by viewModel.healthSetupUiState.collectAsStateWithLifecycle()

    HealthSetupScreen(
        modifier = modifier,
        onWeightChange = viewModel::onWeightChange,
        onHeightChange = viewModel::onHeightChange,
        healthSetupUiState = healthSetupUiState,
    )
}

@Composable
fun HealthSetupScreen(
    modifier: Modifier = Modifier,
    onWeightChange: (String) -> Unit,
    onHeightChange: (String) -> Unit,
    healthSetupUiState: HealthSetupUiState,
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            MyHealthTopAppBar(
                titleRes = R.string.feature_health_setup_title,
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Text(
                text = stringResource(R.string.feature_health_setup_about_you),
                style = MaterialTheme.typography.headlineSmall,
            )

            Text(
                text = stringResource(R.string.feature_health_setup_about_you_description),
                style = MaterialTheme.typography.titleMedium,
            )

            HealthSetupForm(
                modifier = Modifier.weight(1f),
                health = healthSetupUiState,
                onWeightChange = onWeightChange,
                onHeightChange = onHeightChange,
            )

            Text(
                text = stringResource(R.string.feature_health_setup_bmi_preview)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = healthSetupUiState.yourBmi,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Text(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(color = MaterialTheme.colorScheme.primaryContainer)
                        .padding(6.dp),
                    text = stringResource(R.string.feature_health_setup_bmi_normal),
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }

            MHButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = {},
            ) {
                Text(
                    text = stringResource(R.string.feature_health_setup_complete_button)
                )
            }
        }
    }
}

@Preview
@Composable
private fun HealthSetupScreenPreview() {
    MyHealthTheme {
        HealthSetupScreen()
    }
}