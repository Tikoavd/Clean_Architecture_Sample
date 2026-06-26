package com.architecture.core.presentation.extensions

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.architecture.core.presentation.mvi.MviAction
import com.architecture.core.presentation.mvi.MviBaseViewModel
import com.architecture.core.presentation.mvi.MviEffect
import com.architecture.core.presentation.mvi.MviIntent
import com.architecture.core.presentation.mvi.MviState
import kotlinx.coroutines.CoroutineScope

@SuppressLint("ComposableNaming")
@Composable
fun <S : MviState, A : MviAction, I : MviIntent, E : MviEffect>
        MviBaseViewModel<S, A, I, E>.collectEffects(
    lifecycleState: Lifecycle.State = Lifecycle.State.STARTED,
    sideEffect: (suspend CoroutineScope.(effect: E) -> Unit)
) {
    val effectsFlow = effects
    val lifecycleOwner = LocalLifecycleOwner.current

    val callback by rememberUpdatedState(newValue = sideEffect)

    LaunchedEffect(effectsFlow, lifecycleOwner) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(lifecycleState) {
            effectsFlow.collect { callback(it) }
        }
    }
}