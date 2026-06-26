package com.architecture.feature.home.presentation.home.mvi

import androidx.compose.runtime.Stable
import com.architecture.core.presentation.mvi.MviEffect

@Stable
sealed interface HomeEffect : MviEffect {
    data class ShowError(val message: String) : HomeEffect
}