package edu.logiroute.logiroute

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.logiroute.logiroute.ui.components.ActiveFleetGrid
import edu.logiroute.logiroute.ui.components.PackagePriorityBadge
import edu.logiroute.logiroute.ui.components.RouteDetailCard
import edu.logiroute.logiroute.ui.components.VehicleDetailCard
import edu.logiroute.logiroute.ui.components.WarehouseCargoQueueList
import edu.logiroute.logiroute.ui.components.WarehouseIdentityBadge
import edu.logiroute.logiroute.ui.components.WarehouseOperationalOverview
import edu.logiroute.logiroute.ui.components.WarehouseSummaryCard
import edu.logiroute.logiroute.ui.preview.previewActiveWarehouse
import edu.logiroute.logiroute.ui.preview.previewCriticalWarehouse
import edu.logiroute.logiroute.ui.preview.previewDestinationWarehouse
import edu.logiroute.logiroute.ui.preview.previewEmptyCargoWarehouse
import edu.logiroute.logiroute.ui.preview.previewEmptyFleetWarehouse
import edu.logiroute.logiroute.ui.preview.previewEmptyWarehouse
import edu.logiroute.logiroute.ui.preview.previewLowPackage
import edu.logiroute.logiroute.ui.preview.previewOriginWarehouse
import edu.logiroute.logiroute.ui.preview.previewRouteLongTransit
import edu.logiroute.logiroute.ui.preview.previewRouteShortTransit
import edu.logiroute.logiroute.ui.preview.previewStandardPackage
import edu.logiroute.logiroute.ui.preview.previewUrgentOnlyWarehouse
import edu.logiroute.logiroute.ui.preview.previewUrgentPackage
import edu.logiroute.logiroute.ui.preview.previewVehicleHeavyLoad
import edu.logiroute.logiroute.ui.preview.previewVehicleOverloaded
import edu.logiroute.logiroute.ui.preview.previewVehicleSafeLoad
import edu.logiroute.logiroute.ui.preview.previewWarningWarehouse
import edu.logiroute.logiroute.ui.theme.JetBlack

@Composable
fun App() {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(JetBlack)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // ── Active (Safe) ─────────────────────────────────────────────
            WarehouseOperationalOverview(
                warehouse = previewActiveWarehouse,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(600.dp)
            )
            // ── Warning (cargo slightly exceeds fleet) ────────────────────
            WarehouseOperationalOverview(
                warehouse = previewWarningWarehouse,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(600.dp)
            )
            // ── Critical (cargo heavily exceeds fleet) ────────────────────
            WarehouseOperationalOverview(
                warehouse = previewCriticalWarehouse,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(600.dp)
            )
            // ── Empty Cargo (no packages, vehicles exist) ─────────────────
            WarehouseOperationalOverview(
                warehouse = previewEmptyCargoWarehouse,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(600.dp)
            )
            // ── Empty Fleet (packages exist, no vehicles) ─────────────────
            WarehouseOperationalOverview(
                warehouse = previewEmptyFleetWarehouse,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(600.dp)
            )
            // ── Zero State (no packages, no vehicles) ─────────────────────
            WarehouseOperationalOverview(
                warehouse = previewEmptyWarehouse,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(600.dp)
            )
        }
    }
}

@Composable
private fun WeeklyComponents() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(JetBlack)
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // ── Week 1 ────────────────────────────────────────────────────────
        PackagePriorityBadge(pkg = previewUrgentPackage)
        PackagePriorityBadge(pkg = previewStandardPackage)
        PackagePriorityBadge(pkg = previewLowPackage)
        WarehouseIdentityBadge(warehouse = previewOriginWarehouse)
        WarehouseIdentityBadge(warehouse = previewDestinationWarehouse)
        WarehouseSummaryCard(warehouse = previewActiveWarehouse)
        WarehouseSummaryCard(warehouse = previewEmptyWarehouse)

        // ── Week 2 ────────────────────────────────────────────────────────
        VehicleDetailCard(vehicle = previewVehicleSafeLoad, currentLoadKg = 2500.0)
        VehicleDetailCard(vehicle = previewVehicleHeavyLoad, currentLoadKg = 8200.0)
        VehicleDetailCard(vehicle = previewVehicleOverloaded, currentLoadKg = 10500.0)
        RouteDetailCard(route = previewRouteShortTransit)
        RouteDetailCard(route = previewRouteLongTransit)

        // ── Week 3 ────────────────────────────────────────────────────────
        WarehouseCargoQueueList(
            cargoQueue = previewActiveWarehouse.getCargoQueue(),
            modifier = Modifier.fillMaxWidth().height(300.dp)
        )
        WarehouseCargoQueueList(
            cargoQueue = previewUrgentOnlyWarehouse.getCargoQueue(),
            modifier = Modifier.fillMaxWidth().height(300.dp)
        )
        WarehouseCargoQueueList(
            cargoQueue = emptyList(),
            modifier = Modifier.fillMaxWidth().height(200.dp)
        )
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
            modifier = Modifier.fillMaxWidth().height(500.dp)
        )
    }
}
