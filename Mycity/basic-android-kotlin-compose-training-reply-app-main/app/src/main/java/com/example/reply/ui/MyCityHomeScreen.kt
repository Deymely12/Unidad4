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

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.reply.ui.utils.MyCityContentType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityHomeScreen(
    uiState: MyCityUiState,
    contentType: MyCityContentType,
    onCategorySelected: (com.example.reply.data.Category) -> Unit,
    onPlaceSelected: (com.example.reply.data.Place) -> Unit,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            SmallTopAppBar(
                title = { Text(text = "MyCity") }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        // MyCityContent maneja las 3 disposiciones (COMPACT / MEDIUM / EXPANDED)
        MyCityContent(
            categories = uiState.categories,
            places = uiState.places,
            selectedCategory = uiState.selectedCategory,
            selectedPlace = uiState.selectedPlace,
            contentType = contentType,
            onCategoryClick = onCategorySelected,
            onPlaceClick = onPlaceSelected,
            onBackPressed = onBackPressed,
            modifier = Modifier.padding(innerPadding)
        )
    }
}




