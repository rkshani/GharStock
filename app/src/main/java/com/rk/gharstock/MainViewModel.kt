package com.rk.gharstock

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rk.gharstock.feature.onboarding.domain.OnboardingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/** What the activity should show: nothing yet, the first-launch intro, or the main app. */
enum class LaunchState { LOADING, ONBOARDING, APP }

sealed interface MainEvent {
    data object OnboardingFinished : MainEvent
}

@HiltViewModel
class MainViewModel @Inject constructor(
    private val onboardingRepository: OnboardingRepository,
) : ViewModel() {

    val launchState: StateFlow<LaunchState> = onboardingRepository.isCompleted
        .map { completed -> if (completed) LaunchState.APP else LaunchState.ONBOARDING }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), LaunchState.LOADING)

    fun onEvent(event: MainEvent) {
        when (event) {
            MainEvent.OnboardingFinished -> viewModelScope.launch { onboardingRepository.markCompleted() }
        }
    }
}
