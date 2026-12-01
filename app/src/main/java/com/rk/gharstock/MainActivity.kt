package com.rk.gharstock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rk.gharstock.core.ui.theme.GharStockTheme
import com.rk.gharstock.feature.onboarding.OnboardingScreen
import com.rk.gharstock.navigation.GharStockAppContent
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GharStockTheme {
                val launchState by viewModel.launchState.collectAsStateWithLifecycle()
                Surface(modifier = Modifier.fillMaxSize()) {
                    Crossfade(targetState = launchState, label = "launch") { state ->
                        when (state) {
                            // Blank surface for the few milliseconds the preference takes to load.
                            LaunchState.LOADING -> Unit
                            LaunchState.ONBOARDING -> OnboardingScreen(
                                onFinish = { viewModel.onEvent(MainEvent.OnboardingFinished) },
                            )
                            LaunchState.APP -> GharStockAppContent()
                        }
                    }
                }
            }
        }
    }
}
