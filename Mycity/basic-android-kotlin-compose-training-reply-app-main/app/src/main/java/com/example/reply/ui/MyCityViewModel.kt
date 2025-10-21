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

import androidx.lifecycle.ViewModel
import com.example.reply.data.Category
import com.example.reply.data.Place
import com.example.reply.data.DataSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MyCityViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MyCityUiState())
    val uiState: StateFlow<MyCityUiState> = _uiState.asStateFlow()

    /** Selecciona una categoría y actualiza la lista de lugares */
    fun updateSelectedCategory(category: Category) {
        val filteredPlaces = DataSource.places.filter { it.categoryId == category.id }
        _uiState.update {
            it.copy(
                selectedCategory = category,
                places = filteredPlaces,
                selectedPlace = null
            )
        }
    }

    /** Selecciona un lugar dentro de la categoría */
    fun updateSelectedPlace(place: Place) {
        _uiState.update {
            it.copy(selectedPlace = place)
        }
    }

    /** Regresa al nivel anterior (desde detalle a lista, o desde lista a categorías) */
    fun onBackPressed() {
        _uiState.update { state ->
            when {
                state.selectedPlace != null -> state.copy(selectedPlace = null)
                state.selectedCategory != null -> state.copy(selectedCategory = null, places = emptyList())
                else -> state
            }
        }
    }
}


