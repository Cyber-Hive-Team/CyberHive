package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import edu.logiroute.logiroute.ui.preview.previewActiveWarehouse
import edu.logiroute.logiroute.ui.preview.previewCriticalWarehouse
import edu.logiroute.logiroute.ui.preview.previewEmptyCargoWarehouse
import edu.logiroute.logiroute.ui.preview.previewEmptyFleetWarehouse
import edu.logiroute.logiroute.ui.preview.previewEmptyWarehouse
import edu.logiroute.logiroute.ui.preview.previewWarningWarehouse
import edu.logiroute.logiroute.ui.theme.ErrorRed
import edu.logiroute.logiroute.ui.theme.InkBlack
import edu.logiroute.logiroute.ui.theme.JetBlack
import edu.logiroute.logiroute.ui.theme.OnError
import edu.logiroute.logiroute.ui.theme.OnWarning
import edu.logiroute.logiroute.ui.theme.SapphireSky
import edu.logiroute.logiroute.ui.theme.TextPrimary
import edu.logiroute.logiroute.ui.theme.TextSecondary
import edu.logiroute.logiroute.ui.theme.WarningAmber
import org.example.domain.model.Warehouse

private val DESKTOP_BREAKPOINT = 840.dp

@Composable
fun WarehouseOperationalOverview(
    warehouse: Warehouse,
    modifier: Modifier = Modifier
) {
    val cargoQueue = warehouse.getCargoQueue()
    val stationedVehicles = warehouse.getStationedVehicles()

    val totalCargoWeight = cargoQueue.sumOf { it.weight }
    val totalFleetCapacity = stationedVehicles.sumOf { it.maxCapacityKg }
    val excessKg = totalCargoWeight - totalFleetCapacity
    val isOverloaded = excessKg > 0

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isDesktop = maxWidth >= DESKTOP_BREAKPOINT

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(JetBlack)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (isOverloaded) {
                OverloadWarningBanner(excessKg = excessKg)
            }

            WarehouseSummaryCard(
                warehouse = warehouse,
                modifier = Modifier.fillMaxWidth()
            )

            if (isDesktop) {
                DesktopLayout(
                    warehouse = warehouse,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                )
            } else {
                MobileLayout(
                    warehouse = warehouse,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                )
            }
        }
    }
}

@Composable
private fun OverloadWarningBanner(excessKg: Double) {
    val isHeavy = excessKg > 1000.0
    val bannerColor = if (isHeavy) ErrorRed else WarningAmber
    val onBannerColor = if (isHeavy) OnError else OnWarning

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = bannerColor.copy(alpha = 0.12f),
                shape = RoundedCornerShape(8.dp)
            )
            .border(
                width = 1.dp,
                color = bannerColor.copy(alpha = 0.4f),
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .background(color = bannerColor, shape = RoundedCornerShape(4.dp))
                .padding(horizontal = 8.dp, vertical = 3.dp)
        ) {
            Text(
                text = "⚠ OVERLOADED",
                color = onBannerColor,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = "Cargo queue weight exceeds stationed fleet capacity by ${"%.0f".format(excessKg)} kg.",
            color = bannerColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun DesktopLayout(
    warehouse: Warehouse,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        WarehouseCargoQueueList(
            cargoQueue = warehouse.getCargoQueue(),
            modifier = Modifier
                .fillMaxHeight()
                .weight(0.4f)
        )

        ActiveFleetGrid(
            vehicles = warehouse.getStationedVehicles(),
            modifier = Modifier
                .fillMaxHeight()
                .weight(0.6f)
        )
    }
}

@Composable
private fun MobileLayout(
    warehouse: Warehouse,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(0) }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TabRow(
            selectedTab = selectedTab,
            onTabSelected = { selectedTab = it }
        )

        when (selectedTab) {
            0 -> WarehouseCargoQueueList(
                cargoQueue = warehouse.getCargoQueue(),
                modifier = Modifier.fillMaxSize()
            )
            1 -> ActiveFleetGrid(
                vehicles = warehouse.getStationedVehicles(),
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Composable
private fun TabRow(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    val tabs = listOf("Cargo Queue", "Stationed Fleet")

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = InkBlack, shape = RoundedCornerShape(8.dp))
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        tabs.forEachIndexed { index, title ->
            val isSelected = selectedTab == index
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onTabSelected(index) }
                    .background(
                        color = if (isSelected) SapphireSky else InkBlack,
                        shape = RoundedCornerShape(6.dp)
                    )
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = title,
                    color = if (isSelected) TextPrimary else TextSecondary,
                    fontSize = 12.sp,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}

@Preview
@Composable
private fun WarehouseOperationalOverviewActivePreview() {
    WarehouseOperationalOverview(
        warehouse = previewActiveWarehouse,
        modifier = Modifier
            .background(JetBlack)
            .height(600.dp)
    )
}

@Preview
@Composable
private fun WarehouseOperationalOverviewWarningPreview() {
    WarehouseOperationalOverview(
        warehouse = previewWarningWarehouse,
        modifier = Modifier
            .background(JetBlack)
            .height(600.dp)
    )
}

@Preview
@Composable
private fun WarehouseOperationalOverviewCriticalPreview() {
    WarehouseOperationalOverview(
        warehouse = previewCriticalWarehouse,
        modifier = Modifier
            .background(JetBlack)
            .height(600.dp)
    )
}

@Preview
@Composable
private fun WarehouseOperationalOverviewEmptyCargoPreview() {
    WarehouseOperationalOverview(
        warehouse = previewEmptyCargoWarehouse,
        modifier = Modifier
            .background(JetBlack)
            .height(600.dp)
    )
}

@Preview
@Composable
private fun WarehouseOperationalOverviewEmptyFleetPreview() {
    WarehouseOperationalOverview(
        warehouse = previewEmptyFleetWarehouse,
        modifier = Modifier
            .background(JetBlack)
            .height(600.dp)
    )
}

@Preview
@Composable
private fun WarehouseOperationalOverviewZeroStatePreview() {
    WarehouseOperationalOverview(
        warehouse = previewEmptyWarehouse,
        modifier = Modifier
            .background(JetBlack)
            .height(600.dp)
    )
}
