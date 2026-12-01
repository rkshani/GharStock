package com.rk.gharstock.feature.onboarding.domain

import kotlinx.coroutines.flow.Flow

/** Remembers whether the user has already seen the first-launch intro. */
interface OnboardingRepository {
    val isCompleted: Flow<Boolean>

    suspend fun markCompleted()
}
