package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Fix status bar icons (dark icons on light background)
        WindowCompat.getInsetsController(window, window.decorView)
            ?.isAppearanceLightStatusBars = true

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ProductionScreen()
                }
            }
        }
    }
}

@Composable
fun ProductionScreen() {

    // Sample master data (we will later move to database)
    val units = listOf("Unit 1", "Unit 2")
    val frames = listOf("RF1", "RF2", "RF3")
    val fibers = listOf("Tencel", "Bamboo", "Excel")
    val features = listOf("Compact", "Siro", "Hosiery")

    // State
    var selectedUnit by remember { mutableStateOf(units[0]) }
    var selectedFrame by remember { mutableStateOf(frames[0]) }
    var selectedFiber by remember { mutableStateOf(fibers[0]) }

    var unitExpanded by remember { mutableStateOf(false) }
    var frameExpanded by remember { mutableStateOf(false) }
    var fiberExpanded by remember { mutableStateOf(false) }

    var count by remember { mutableStateOf("") }
    var production by remember { mutableStateOf("") }

    val selectedFeatures = remember { mutableStateListOf<String>() }

    Column(
        modifier = Modifier
            .safeDrawingPadding()
            .padding(16.dp)
    ) {

        Text("Production Entry", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        // UNIT DROPDOWN
        DropdownField("Unit", selectedUnit, units, unitExpanded,
            onExpand = { unitExpanded = true },
            onDismiss = { unitExpanded = false },
            onSelect = {
                selectedUnit = it
                unitExpanded = false
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // FRAME DROPDOWN
        DropdownField("Frame", selectedFrame, frames, frameExpanded,
            onExpand = { frameExpanded = true },
            onDismiss = { frameExpanded = false },
            onSelect = {
                selectedFrame = it
                frameExpanded = false
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // FIBER DROPDOWN
        DropdownField("Fiber", selectedFiber, fibers, fiberExpanded,
            onExpand = { fiberExpanded = true },
            onDismiss = { fiberExpanded = false },
            onSelect = {
                selectedFiber = it
                fiberExpanded = false
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // COUNT INPUT
        OutlinedTextField(
            value = count,
            onValueChange = { count = it },
            label = { Text("Count (30s / 2/60)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // FEATURES (CHIPS)
        Text("Yarn Features")

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            features.forEach { feature ->
                FilterChip(
                    selected = selectedFeatures.contains(feature),
                    onClick = {
                        if (selectedFeatures.contains(feature)) {
                            selectedFeatures.remove(feature)
                        } else {
                            selectedFeatures.add(feature)
                        }
                    },
                    label = { Text(feature) },
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // PRODUCTION INPUT
        OutlinedTextField(
            value = production,
            onValueChange = { production = it },
            label = { Text("Production (kg)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // SAVE BUTTON
        Button(onClick = {
            println(
                "Saved → Unit: $selectedUnit, Frame: $selectedFrame, Fiber: $selectedFiber, Count: $count, Features: $selectedFeatures, Production: $production"
            )
        }) {
            Text("Save")
        }
    }
}

// Reusable Dropdown Component
@Composable
fun DropdownField(
    label: String,
    selected: String,
    options: List<String>,
    expanded: Boolean,
    onExpand: () -> Unit,
    onDismiss: () -> Unit,
    onSelect: (String) -> Unit
) {
    Column {
        Text(label)
        Box {
            OutlinedButton(onClick = onExpand) {
                Text(selected)
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = onDismiss
            ) {
                options.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = { onSelect(it) }
                    )
                }
            }
        }
    }
}
