/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.reply.ui

import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.reply.ui.utils.getMyCityContentType

/**
 * Punto de entrada Composable para MyCity.
 * Detecta el tipo de layout y delega la UI al HomeScreen.
 */
@Composable
fun MyCityApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
    viewModel: MyCityViewModel = viewModel()
) {
    // Obtenemos el estado actual
    val state = viewModel.uiState.collectAsState().value

    // Mapeamos el ancho de ventana a nuestro tipo de contenido (COMPACT / MEDIUM / EXPANDED)
    val contentType = getMyCityContentType(windowSize)

    // Llamamos al root screen que contiene topbar + contenido adaptativo
    MyCityHomeScreen(
        uiState = state,
        contentType = contentType,
        onCategorySelected = { category -> viewModel.updateSelectedCategory(category) },
        onPlaceSelected = { place -> viewModel.updateSelectedPlace(place) },
        onBackPressed = { viewModel.onBackPressed() },
        modifier = modifier
    )
}

