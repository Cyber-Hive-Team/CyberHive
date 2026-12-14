package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.logiroute.logiroute.ui.preview.previewVehicleHeavyLoad
import edu.logiroute.logiroute.ui.preview.previewVehicleOverloaded
import edu.logiroute.logiroute.ui.preview.previewVehicleSafeLoad
import edu.logiroute.logiroute.ui.theme.ErrorRed
import edu.logiroute.logiroute.ui.theme.JetBlack
import edu.logiroute.logiroute.ui.theme.OnError
import edu.logiroute.logiroute.ui.theme.OnWarning
import edu.logiroute.logiroute.ui.theme.TextSecondary
import edu.logiroute.logiroute.ui.theme.WarningAmber
import org.example.domain.model.Vehicle

private const val WARNING_THRESHOLD = 0.85
private val CARD_SHAPE = RoundedCornerShape(12.dp)
private val CARD_SHAPE_WITH_BANNER = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)

@Composable
fun ActiveFleetGrid(
    vehicles: List<Vehicle>,
    vehicleLoads: Map<String, Double> = emptyMap(),
    modifier: Modifier = Modifier,
) {
    if (vehicles.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No vehicles stationed",
                color = TextSecondary
            )
        }
        return
    }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 280.dp),
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(
            items = vehicles,
            key = { it.id }
        ) { vehicle ->
            val currentLoad = vehicleLoads[vehicle.id] ?: 0.0
            val ratio = if (vehicle.maxCapacityKg > 0) currentLoad / vehicle.maxCapacityKg else 0.0
            val warningColor: Color? = when {
                ratio > 1.0 -> ErrorRed
                ratio > WARNING_THRESHOLD -> WarningAmber
                else -> null
            }

            FleetGridItem(
                vehicle = vehicle,
                currentLoadKg = currentLoad,
                warningColor = warningColor
            )
        }
    }
}

@Composable
private fun FleetGridItem(
    vehicle: Vehicle,
    currentLoadKg: Double,
    warningColor: Color?,
    modifier: Modifier = Modifier
) {
    val cardModifier = if (warningColor != null)
        modifier.border(width = 1.5.dp, color = warningColor, shape = CARD_SHAPE)
    else
        modifier

    Column(modifier = cardModifier) {
        VehicleDetailCard(
            vehicle = vehicle,
            currentLoadKg = currentLoadKg,
            shape = if (warningColor != null) CARD_SHAPE_WITH_BANNER else CARD_SHAPE,
            modifier = Modifier.fillMaxWidth()
        )

        if (warningColor != null) {
            OverloadBanner(
                currentLoadKg = currentLoadKg,
                exceedKg = currentLoadKg - vehicle.maxCapacityKg,
                isOverloaded = currentLoadKg > vehicle.maxCapacityKg,
                warningColor = warningColor,
                onWarningColor = if (warningColor == ErrorRed) OnError else OnWarning
            )
        }
    }
}

@Composable
private fun OverloadBanner(
    currentLoadKg: Double,
    exceedKg: Double,
    isOverloaded: Boolean,
    warningColor: Color,
    onWarningColor: Color
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = warningColor.copy(alpha = 0.08f),
                shape = RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp)
            )
            .border(
                width = 1.dp,
                color = warningColor.copy(alpha = 0.3f),
                shape = RoundedCornerShape(bottomStart = 12.dp, bottomEnd = 12.dp)
            )
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .background(
                    color = warningColor,
                    shape = RoundedCornerShape(4.dp)
                )
                .padding(horizontal = 8.dp, vertical = 3.dp)
        ) {
            Text(
                text = if (isOverloaded) "⚠ Overloaded" else "⚠ Near Capacity",
                color = onWarningColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }

        BannerRow(
            label = "Current load",
            value = "%.0f kg".format(currentLoadKg),
            valueColor = warningColor
        )

        if (isOverloaded) {
            BannerRow(
                label = "Exceeds by",
                value = "+ %.0f kg".format(exceedKg),
                valueColor = warningColor
            )
        }
    }
}

@Composable
private fun BannerRow(
    label: String,
    value: String,
    valueColor: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = TextSecondary, fontSize = 11.sp)
        Text(text = value, color = valueColor, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview
@Composable
private fun ActiveFleetGridPreview() {
    ActiveFleetGrid(
        vehicles = listOf(
            previewVehicleSafeLoad,
            previewVehicleHeavyLoad,
            previewVehicleOverloaded
        ),
        vehicleLoads = mapOf(
            previewVehicleSafeLoad.id to 2500.0,
            previewVehicleHeavyLoad.id to 8600.0,
            previewVehicleOverloaded.id to 10500.0
        ),
        modifier = Modifier
            .background(JetBlack)
            .padding(8.dp)
            .fillMaxWidth()
    )
}

@Preview
@Composable
private fun ActiveFleetGridSafeOnlyPreview() {
    ActiveFleetGrid(
        vehicles = listOf(previewVehicleSafeLoad),
        vehicleLoads = mapOf(previewVehicleSafeLoad.id to 2500.0),
        modifier = Modifier
            .background(JetBlack)
            .padding(8.dp)
            .fillMaxWidth()
    )
}

@Preview
@Composable
private fun ActiveFleetGridEmptyPreview() {
    ActiveFleetGrid(
        vehicles = emptyList(),
        modifier = Modifier
            .background(JetBlack)
            .padding(8.dp)
            .fillMaxWidth()
    )
}
