package com.architecture.feature.home.presentation.home.mvi

import com.architecture.core.presentation.mvi.MviEffect

sealed interface HomeEffect : MviEffect {
    data class ShowError(val message: String) : HomeEffect
}
