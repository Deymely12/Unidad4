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
package com.example.reply.data

import com.example.reply.R

object DataSource {

    val categories = listOf(
        Category(1, "Turismo", R.drawable.turismo),
        Category(2, "Comida", R.drawable.comida),
        Category(3, "Parques", R.drawable.parque),
        Category(4, "Shopping", R.drawable.shopping),
        Category(5, "Kids", R.drawable.kids)
    )

    val places = listOf(
        // Turismo
        Place(1, 1, "Cerro de la Libertad", "Mirador natural con gran vista panorámica.", R.drawable.turismo_1),
        Place(2, 1, "Museo Regional", "Descubre la historia y cultura local.", R.drawable.turismo_2),
        Place(3, 1, "Catedral Central", "Arquitectura colonial y eventos culturales.", R.drawable.turismo_3),

        // Comida
        Place(4, 2, "Café Andino", "Café artesanal con granos locales.", R.drawable.cafe1),
        Place(5, 2, "La Esquina Gourmet", "Restaurante moderno con platos típicos.", R.drawable.restaurante1),
        Place(6, 2, "Sabores del Valle", "Comida tradicional con ambiente familiar.", R.drawable.restaurante2),

        // Parques
        Place(7, 3, "Parque Central", "Amplias áreas verdes para descansar.", R.drawable.parque1),
        Place(8, 3, "Jardín Botánico", "Flora regional y espacios tranquilos.", R.drawable.parque2),
        Place(9, 3, "EcoParque Familiar", "Ideal para paseos y picnic.", R.drawable.parque3),

        // Shopping
        Place(10, 4, "Mall del Valle", "Centro comercial moderno y amplio.", R.drawable.mall1),
        Place(11, 4, "Plaza Huancayo", "Tiendas, cine y comida rápida.", R.drawable.mall2),
        Place(12, 4, "Mercado Artesanal", "Productos locales y souvenirs.", R.drawable.mall3),

        // Kids
        Place(13, 5, "Playland", "Juegos y diversión para niños.", R.drawable.kids1),
        Place(14, 5, "MiniZoo", "Animales pequeños y actividades educativas.", R.drawable.kids2),
        Place(15, 5, "Museo Interactivo", "Aprendizaje divertido para toda la familia.", R.drawable.kids3)
    )
}
