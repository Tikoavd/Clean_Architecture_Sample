package com.architecture.feature.home.presentation.home.mvi

import com.architecture.core.presentation.mvi.MviState
import com.architecture.feature.home.presentation.models.CategoryUI
import com.architecture.feature.home.presentation.models.ProductStatisticsUI
import com.architecture.feature.home.presentation.models.ProductUI

data class HomeState(
    val isLoading: Boolean = true,
    val categories: List<CategoryUI> = emptyList(),
    val categoryId: Int? = null,
    val products: List<ProductUI> = emptyList(),
    val query: String = "",
    val isBottomSheetLoading: Boolean = false,
    val statistics: ProductStatisticsUI? = null
) : MviState
