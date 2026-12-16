package com.example.myhealth.ui.health.setup

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myhealth.R
import com.example.myhealth.core.designsystem.theme.MyHealthTheme
import com.example.myhealth.ui.health.components.MeasurementInput

@Composable
fun HealthSetupForm(
    modifier: Modifier = Modifier,
    health: HealthSetupUiState,
    onWeightChange: (String) -> Unit,
    onHeightChange: (String) -> Unit,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .imePadding(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.feature_health_setup_gender),
            style = MaterialTheme.typography.headlineSmall,
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            OutlinedCard(
                modifier = Modifier.weight(1f),
                onClick = {},
                border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.tertiary),
            ) {
                Text(
                    text = "Female",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    textAlign = TextAlign.Center,
                )
            }

            OutlinedCard(
                modifier = Modifier.weight(1f),
                onClick = {},
                border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.tertiaryContainer),
            ) {
                Text(
                    text = "Male",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    textAlign = TextAlign.Center,
                )
            }
        }

        HorizontalDivider()

        Text(
            text = stringResource(R.string.feature_health_setup_birth_year),
            style = MaterialTheme.typography.headlineSmall,
        )

        MeasurementInput(
            value = health.birthYear,
            onValueChange = {},
            unit = stringResource(R.string.feature_health_setup_year),
        )

        HorizontalDivider()

        Text(
            text = stringResource(R.string.feature_health_setup_body_information),
            style = MaterialTheme.typography.headlineSmall,
        )

        Text(
            text = stringResource(R.string.feature_health_setup_body_information_description),
            style = MaterialTheme.typography.titleMedium,
        )

        MeasurementInput(
            value = health.weight,
            onValueChange = onWeightChange,
            unit = stringResource(R.string.feature_health_setup_body_information_kg),
        )

        MeasurementInput(
            value = health.height,
            onValueChange = onHeightChange,
            unit = stringResource(R.string.feature_health_setup_body_information_cm),
        )

        HorizontalDivider()

        Text(
            text = stringResource(R.string.feature_health_setup_body_measurements),
            style = MaterialTheme.typography.headlineSmall,
        )

        Text(
            text = stringResource(R.string.feature_health_setup_body_measurement_description),
            style = MaterialTheme.typography.titleMedium,
        )

        MeasurementInput(
            value = health.chest,
            onValueChange = {},
            unit = stringResource(R.string.feature_health_setup_body_information_cm),
        )

        MeasurementInput(
            value = health.waist,
            onValueChange = {},
            unit = stringResource(R.string.feature_health_setup_body_information_cm),
        )

        MeasurementInput(
            value = health.hip,
            onValueChange = {},
            unit = stringResource(R.string.feature_health_setup_body_information_cm),
        )

        MeasurementInput(
            value = health.upperArm,
            onValueChange = {},
            unit = stringResource(R.string.feature_health_setup_body_information_cm),
        )

        MeasurementInput(
            value = health.thigh,
            onValueChange = {},
            unit = stringResource(R.string.feature_health_setup_body_information_cm),
        )
    }
}

@Preview
@Composable
private fun HealthSetupFormPreview() {
    MyHealthTheme {
        HealthSetupForm(
            health = HealthSetupUiState(),
            onWeightChange = {},
            onHeightChange = {}
        )
    }
}