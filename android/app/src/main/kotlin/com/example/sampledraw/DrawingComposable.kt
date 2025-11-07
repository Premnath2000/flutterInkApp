package com.example.sampledraw


import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.ink.authoring.InProgressStrokesView
import androidx.ink.brush.StockBrushes
import com.example.sampledraw.theme.InkPlaygroundTheme


@Composable
fun DrawingComposableScreen() {
    InkPlaygroundTheme {
        Scaffold(
        ) { innerPadding ->
            var family by remember { mutableStateOf(StockBrushes.marker()) }
            var size by remember { mutableFloatStateOf(5f) }
            var dashed by remember { mutableStateOf(false) }

            val inProgressStrokesView: InProgressStrokesView =
                rememberInProgressStrokesView()
            val strokeAuthoringState: StrokeAuthoringState =
                rememberStrokeAuthoringState(inProgressStrokesView)

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .padding(innerPadding)
                    .padding(vertical = 16.dp, horizontal = 16.dp),
            ) {
                InkCanvas(
                    family = family,
                    size = size,
                    color = MaterialTheme.colorScheme.onSurface,
                    strokeActionInferer = { strokeAuthoringState ->
                        if (dashed) {
                            if ((strokeAuthoringState.moveEventCount / 5) % 2 == 0) {
                                if (strokeAuthoringState.moveEventCount % 5 != 4) {
                                    StrokeAction.Update
                                } else {
                                    StrokeAction.Finish
                                }
                            } else {
                                if (strokeAuthoringState.moveEventCount % 5 == 4) {
                                    StrokeAction.Start
                                } else {
                                    StrokeAction.Skip
                                }
                            }
                        } else {
                            StrokeAction.Update
                        }
                    },
                    inProgressStrokesView = inProgressStrokesView,
                    strokeAuthoringState = strokeAuthoringState,
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.onSurface,
                            shape = RoundedCornerShape(16.dp)
                        )
                        .clip(RoundedCornerShape(16.dp))
                )
            }
        }
    }
}
