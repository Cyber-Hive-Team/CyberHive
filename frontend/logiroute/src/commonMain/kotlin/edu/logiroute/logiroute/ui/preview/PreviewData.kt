package edu.logiroute.logiroute.ui.preview

import org.example.domain.model.Package
import org.example.domain.model.Priority
import org.example.domain.model.RegionalZone
import org.example.domain.model.Route
import org.example.domain.model.Vehicle
import org.example.domain.model.Warehouse

val previewOriginWarehouse = Warehouse(
    id = "WH-001",
    name = "North Hub",
    regionalZone = RegionalZone.NORTH,
    latitude = 33.5,
    longitude = 36.3
)

val previewDestinationWarehouse = Warehouse(
    id = "WH-002",
    name = "Central Hub",
    regionalZone = RegionalZone.CENTRAL,
    latitude = 34.0,
    longitude = 36.8
)

val previewWestWarehouse = Warehouse(
    id = "WH-003",
    name = "West Distribution Center",
    regionalZone = RegionalZone.WEST,
    latitude = 33.8,
    longitude = 35.9
)

val previewUrgentPackage = Package(
    id = "PKG-000001",
    weight = 8.5,
    priority = Priority.URGENT,
    originWarehouse = previewOriginWarehouse,
    destinationWarehouse = previewDestinationWarehouse
)

val previewStandardPackage = Package(
    id = "PKG-000002",
    weight = 3.2,
    priority = Priority.STANDARD,
    originWarehouse = previewOriginWarehouse,
    destinationWarehouse = previewDestinationWarehouse
)

val previewLowPackage = Package(
    id = "PKG-000003",
    weight = 15.0,
    priority = Priority.LOW,
    originWarehouse = previewOriginWarehouse,
    destinationWarehouse = previewDestinationWarehouse
)

val previewActiveWarehouse = Warehouse(
    id = "WH-005",
    name = "East Logistics Hub",
    regionalZone = RegionalZone.EAST,
    latitude = 33.1,
    longitude = 37.2
).apply {
    addPackages(
        listOf(
            Package(
                id = "PKG-000010",
                weight = 5.0,
                priority = Priority.URGENT,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewDestinationWarehouse
            ),
            Package(
                id = "PKG-000011",
                weight = 12.0,
                priority = Priority.STANDARD,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewDestinationWarehouse
            ),
            Package(
                id = "PKG-000012",
                weight = 3.5,
                priority = Priority.LOW,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewDestinationWarehouse
            )
        )
    )
    addVehicles(
        listOf(
            Vehicle(
                id = "TRK-0001",
                maxCapacityKg = 500.0,
                costPerKm = 1.5,
                currentHub = previewOriginWarehouse
            ),
            Vehicle(
                id = "TRK-0002",
                maxCapacityKg = 300.0,
                costPerKm = 1.2,
                currentHub = previewOriginWarehouse
            )
        )
    )
}

val previewEmptyWarehouse = Warehouse(
    id = "WH-006",
    name = "South Depot",
    regionalZone = RegionalZone.SOUTH,
    latitude = 32.5,
    longitude = 36.0
)

val previewUrgentOnlyWarehouse = Warehouse(
    id = "WH-010",
    name = "Urgent Only Hub",
    regionalZone = RegionalZone.NORTH,
    latitude = 33.5,
    longitude = 36.3
).apply {
    addPackages(
        listOf(
            Package(
                id = "PKG-100001",
                weight = 10.0,
                priority = Priority.URGENT,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewDestinationWarehouse
            ),
            Package(
                id = "PKG-100002",
                weight = 7.5,
                priority = Priority.URGENT,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewWestWarehouse
            ),
            Package(
                id = "PKG-100003",
                weight = 4.0,
                priority = Priority.URGENT,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewDestinationWarehouse
            )
        )
    )
}

val previewVehicleSafeLoad = Vehicle(
    id = "TRK-0010",
    maxCapacityKg = 10000.0,
    costPerKm = 4.50,
    currentHub = previewOriginWarehouse
)

val previewVehicleHeavyLoad = Vehicle(
    id = "TRK-0011",
    maxCapacityKg = 10000.0,
    costPerKm = 3.20,
    currentHub = previewDestinationWarehouse
)

val previewVehicleOverloaded = Vehicle(
    id = "TRK-0012",
    maxCapacityKg = 10000.0,
    costPerKm = 5.75,
    currentHub = previewOriginWarehouse
)

val previewLongNameWarehouseA = Warehouse(
    id = "WH-007",
    name = "Northern International Distribution & Logistics Center",
    regionalZone = RegionalZone.NORTH,
    latitude = 35.0,
    longitude = 37.5
)

val previewLongNameWarehouseB = Warehouse(
    id = "WH-008",
    name = "Southern Cross-Country Freight & Cargo Terminal",
    regionalZone = RegionalZone.SOUTH,
    latitude = 31.5,
    longitude = 34.8
)

val previewRouteShortTransit = Route(
    id = "RT-00001",
    distanceKm = 85.0,
    typicalDelayMin = 30,
    originWarehouse = previewOriginWarehouse,
    destinationWarehouse = previewDestinationWarehouse
)

val previewRouteLongTransit = Route(
    id = "RT-00002",
    distanceKm = 920.0,
    typicalDelayMin = 150,
    originWarehouse = previewLongNameWarehouseA,
    destinationWarehouse = previewLongNameWarehouseB
)

// ── Week 3: WarehouseOperationalOverview preview data ─────────────────────────

// Warning state: cargo slightly exceeds fleet capacity (< 1000 kg over)
val previewWarningWarehouse = Warehouse(
    id = "WH-020",
    name = "Warning State Hub",
    regionalZone = RegionalZone.EAST,
    latitude = 33.5,
    longitude = 36.3
).apply {
    addPackages(
        listOf(
            Package(
                id = "PKG-200001",
                weight = 600.0,
                priority = Priority.URGENT,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewDestinationWarehouse
            ),
            Package(
                id = "PKG-200002",
                weight = 300.0,
                priority = Priority.STANDARD,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewDestinationWarehouse
            )
        )
    )
    addVehicles(
        listOf(
            Vehicle(
                id = "TRK-2001",
                maxCapacityKg = 800.0,
                costPerKm = 2.0,
                currentHub = previewOriginWarehouse
            )
        )
    )
}

// Critical state: cargo heavily exceeds fleet capacity (> 1000 kg over)
val previewCriticalWarehouse = Warehouse(
    id = "WH-021",
    name = "Critical Overload Hub",
    regionalZone = RegionalZone.WEST,
    latitude = 33.8,
    longitude = 35.9
).apply {
    addPackages(
        listOf(
            Package(
                id = "PKG-210001",
                weight = 1500.0,
                priority = Priority.URGENT,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewDestinationWarehouse
            ),
            Package(
                id = "PKG-210002",
                weight = 1200.0,
                priority = Priority.URGENT,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewWestWarehouse
            ),
            Package(
                id = "PKG-210003",
                weight = 800.0,
                priority = Priority.STANDARD,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewDestinationWarehouse
            )
        )
    )
    addVehicles(
        listOf(
            Vehicle(
                id = "TRK-2101",
                maxCapacityKg = 1000.0,
                costPerKm = 3.0,
                currentHub = previewOriginWarehouse
            )
        )
    )
}

// Empty cargo: no packages, vehicles exist
val previewEmptyCargoWarehouse = Warehouse(
    id = "WH-022",
    name = "Empty Cargo Hub",
    regionalZone = RegionalZone.CENTRAL,
    latitude = 34.0,
    longitude = 36.8
).apply {
    addVehicles(
        listOf(
            Vehicle(
                id = "TRK-2201",
                maxCapacityKg = 5000.0,
                costPerKm = 2.5,
                currentHub = previewOriginWarehouse
            ),
            Vehicle(
                id = "TRK-2202",
                maxCapacityKg = 3000.0,
                costPerKm = 1.8,
                currentHub = previewDestinationWarehouse
            )
        )
    )
}

// Empty fleet: packages exist, no vehicles
val previewEmptyFleetWarehouse = Warehouse(
    id = "WH-023",
    name = "Empty Fleet Hub",
    regionalZone = RegionalZone.SOUTH,
    latitude = 32.5,
    longitude = 36.0
).apply {
    addPackages(
        listOf(
            Package(
                id = "PKG-230001",
                weight = 200.0,
                priority = Priority.URGENT,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewDestinationWarehouse
            ),
            Package(
                id = "PKG-230002",
                weight = 150.0,
                priority = Priority.LOW,
                originWarehouse = previewOriginWarehouse,
                destinationWarehouse = previewWestWarehouse
            )
        )
    )
}
