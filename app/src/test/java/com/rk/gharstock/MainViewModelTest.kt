package com.rk.gharstock

import app.cash.turbine.test
import com.rk.gharstock.feature.onboarding.domain.OnboardingRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {

    private class FakeOnboardingRepository(completed: Boolean) : OnboardingRepository {
        override val isCompleted = MutableStateFlow(completed)
        override suspend fun markCompleted() {
            isCompleted.value = true
        }
    }

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `shows onboarding first, then app after finishing`() = runTest {
        val viewModel = MainViewModel(FakeOnboardingRepository(completed = false))

        viewModel.launchState.test {
            assertEquals(LaunchState.ONBOARDING, awaitItem())
            viewModel.onEvent(MainEvent.OnboardingFinished)
            assertEquals(LaunchState.APP, awaitItem())
        }
    }

    @Test
    fun `goes straight to app when onboarding was already seen`() = runTest {
        val viewModel = MainViewModel(FakeOnboardingRepository(completed = true))

        viewModel.launchState.test {
            assertEquals(LaunchState.APP, awaitItem())
        }
    }
}
