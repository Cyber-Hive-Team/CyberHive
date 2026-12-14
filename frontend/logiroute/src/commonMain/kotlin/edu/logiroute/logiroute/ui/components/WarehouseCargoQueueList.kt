package edu.logiroute.logiroute.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import edu.logiroute.logiroute.ui.preview.previewActiveWarehouse
import edu.logiroute.logiroute.ui.preview.previewUrgentOnlyWarehouse
import edu.logiroute.logiroute.ui.theme.Border
import edu.logiroute.logiroute.ui.theme.InkBlack
import edu.logiroute.logiroute.ui.theme.TextPrimary
import edu.logiroute.logiroute.ui.theme.TextSecondary
import org.example.domain.model.Package
import org.example.domain.model.Priority
import androidx.compose.ui.tooling.preview.Preview

private val priorityOrder = listOf(
    Priority.URGENT,
    Priority.STANDARD,
    Priority.LOW
)

@Composable
fun WarehouseCargoQueueList(
    cargoQueue: List<Package>,
    modifier: Modifier = Modifier
) {
    if (cargoQueue.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "No Packages Yet",
                    color = TextPrimary
                )

                Text(
                    text = "There are currently no packages in this warehouse queue.",
                    color = TextSecondary
                )
            }
        }
        return
    }

    val groupedPackages = cargoQueue.groupBy { it.priority }

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        priorityOrder.forEach { priority ->
            val packagesForPriority = groupedPackages[priority].orEmpty()
            if (packagesForPriority.isEmpty()) return@forEach

            stickyHeader(
                key = "header-${priority.name}",
                contentType = "priority-header"
            ) {
                val borderColor = Border
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(InkBlack)
                        .drawBehind {
                            drawLine(
                                color = borderColor,
                                start = Offset(0f, size.height),
                                end = Offset(size.width, size.height),
                                strokeWidth = 1.dp.toPx()
                            )
                        }
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = priority.name,
                        color = TextPrimary
                    )
                    Text(
                        text = "${packagesForPriority.size}",
                        color = TextSecondary
                    )
                }
            }
            items(
                items = packagesForPriority,
                key = { it.id },
                contentType = { "package" }
            ) { pkg ->
                PackageQueueItem(pkg = pkg)
            }
        }
    }
}

@Composable
private fun PackageQueueItem(
    pkg: Package,
    modifier: Modifier = Modifier.fillMaxWidth()
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PackagePriorityBadge(
            pkg = pkg
        )

        Text(
            text = "Destination: ${pkg.destinationWarehouse.name}",
            color = TextSecondary
        )
    }
}

@Preview
@Composable
private fun WarehouseCargoQueueListPreview() {
    WarehouseCargoQueueList(
        cargoQueue = previewActiveWarehouse.getCargoQueue()
    )
}

@Preview
@Composable
private fun WarehouseCargoQueueListSinglePriorityPreview() {
    WarehouseCargoQueueList(
        cargoQueue = previewUrgentOnlyWarehouse.getCargoQueue()
    )
}

@Preview
@Composable
private fun WarehouseCargoQueueListEmptyPreview() {
    WarehouseCargoQueueList(
        cargoQueue = emptyList()
    )
}
