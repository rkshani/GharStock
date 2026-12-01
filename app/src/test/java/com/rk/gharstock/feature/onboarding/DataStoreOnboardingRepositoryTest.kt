package com.rk.gharstock.feature.onboarding

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.rk.gharstock.feature.onboarding.data.DataStoreOnboardingRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class DataStoreOnboardingRepositoryTest {

    @get:Rule
    val tempFolder = TemporaryFolder()

    private val testScope = TestScope(UnconfinedTestDispatcher())

    private fun repository(): DataStoreOnboardingRepository =
        DataStoreOnboardingRepository(
            PreferenceDataStoreFactory.create(scope = testScope.backgroundScope) {
                File(tempFolder.root, "test.preferences_pb")
            },
        )

    @Test
    fun `not completed on first launch`() = testScope.runTest {
        assertFalse(repository().isCompleted.first())
    }

    @Test
    fun `completed after markCompleted`() = testScope.runTest {
        val repository = repository()
        repository.markCompleted()
        assertTrue(repository.isCompleted.first())
    }
}
