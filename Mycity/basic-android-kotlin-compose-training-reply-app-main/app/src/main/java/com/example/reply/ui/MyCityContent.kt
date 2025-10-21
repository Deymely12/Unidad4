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

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.reply.data.Category
import com.example.reply.data.Place
import com.example.reply.ui.utils.MyCityContentType

/**
 * Contenido adaptativo que soporta:
 * - COMPACT  : un panel (categorías o lista o detalle, controlado por selectedCategory/selectedPlace)
 * - MEDIUM   : dos paneles (lista + detalle)
 * - EXPANDED : tres paneles (categorías + lista + detalle)
 */
@Composable
fun MyCityContent(
    categories: List<Category>,
    places: List<Place>,
    selectedCategory: Category?,
    selectedPlace: Place?,
    contentType: MyCityContentType,
    onCategoryClick: (Category) -> Unit,
    onPlaceClick: (Place) -> Unit,
    onBackPressed: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (contentType) {
        MyCityContentType.COMPACT -> {
            // En móvil mostramos primero categorías; cuando se selecciona una categoría se muestran sus lugares.
            CompactPane(
                categories = categories,
                places = places,
                selectedCategory = selectedCategory,
                selectedPlace = selectedPlace,
                onCategoryClick = onCategoryClick,
                onPlaceClick = onPlaceClick,
                modifier = modifier
            )
        }

        MyCityContentType.MEDIUM -> {
            // Dos paneles: lista (categorías o lugares según selección) + detalle
            Row(modifier = modifier.fillMaxSize()) {
                // izquierda: lista
                Box(modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()) {
                    ListPanel(
                        categories = categories,
                        places = places,
                        selectedCategory = selectedCategory,
                        onCategoryClick = onCategoryClick,
                        onPlaceClick = onPlaceClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                // derecha: detalle
                Box(modifier = Modifier
                    .weight(1f)
                    .fillMaxSize()) {
                    MyCityDetailScreen(place = selectedPlace, modifier = Modifier.fillMaxSize())
                }
            }
        }

        MyCityContentType.EXPANDED -> {
            // Tres paneles: categorías | lista filtrada | detalle
            Row(modifier = modifier.fillMaxSize()) {
                // Panel 1: categorías
                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    CategoryPanel(
                        categories = categories,
                        onCategoryClick = onCategoryClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Panel 2: lista filtrada por selectedCategory
                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    ListPanel(
                        categories = categories,
                        places = places,
                        selectedCategory = selectedCategory,
                        onCategoryClick = onCategoryClick,
                        onPlaceClick = onPlaceClick,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                // Panel 3: detalle
                Box(modifier = Modifier.weight(1f).fillMaxSize()) {
                    MyCityDetailScreen(place = selectedPlace, modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}

/* ---- Componentes auxiliares dentro de este archivo para mantener la coherencia ---- */

@Composable
private fun CategoryPanel(
    categories: List<Category>,
    onCategoryClick: (Category) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(12.dp)) {
        Text(text = "Categorías", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(bottom = 8.dp))
        LazyColumn {
            items(categories) { c ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onCategoryClick(c) }
                        .padding(8.dp)
                ) {
                    Image(
                        painter = painterResource(c.imageRes),
                        contentDescription = c.name,
                        modifier = Modifier.size(56.dp),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(text = c.name, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
private fun ListPanel(
    categories: List<Category>,
    places: List<Place>,
    selectedCategory: Category?,
    onCategoryClick: (Category) -> Unit,
    onPlaceClick: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(12.dp)) {
        if (selectedCategory == null) {
            // mostrarmos las categorías (entrada a lista)
            Text("Explora categorías", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(bottom = 8.dp))
            LazyColumn {
                items(categories) { cat ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onCategoryClick(cat) }
                            .padding(8.dp)
                    ) {
                        Image(
                            painter = painterResource(cat.imageRes),
                            contentDescription = cat.name,
                            modifier = Modifier.size(64.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(cat.name, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        } else {
            // lista de lugares filtrada por selectedCategory
            Text("Lugares en ${selectedCategory.name}", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(bottom = 8.dp))
            val filtered = places.filter { it.categoryId == selectedCategory.id }
            LazyColumn {
                items(filtered) { place ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onPlaceClick(place) }
                            .padding(8.dp)
                    ) {
                        Image(
                            painter = painterResource(place.imageRes),
                            contentDescription = place.name,
                            modifier = Modifier.size(64.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(place.name, style = MaterialTheme.typography.bodyLarge)
                            Text(place.description, style = MaterialTheme.typography.bodyMedium, maxLines = 2)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CompactPane(
    categories: List<Category>,
    places: List<Place>,
    selectedCategory: Category?,
    selectedPlace: Place?,
    onCategoryClick: (Category) -> Unit,
    onPlaceClick: (Place) -> Unit,
    modifier: Modifier = Modifier
) {
    // Compact pane: si no hay categoría seleccionada mostramos categorías,
    // si hay categoría seleccionada mostramos lista, y la navegación hacia detalle
    // se realiza mediante el ViewModel (selectedPlace) que el host debe gestionar.
    ListPanel(
        categories = categories,
        places = places,
        selectedCategory = selectedCategory,
        onCategoryClick = onCategoryClick,
        onPlaceClick = onPlaceClick,
        modifier = modifier
    )
}


