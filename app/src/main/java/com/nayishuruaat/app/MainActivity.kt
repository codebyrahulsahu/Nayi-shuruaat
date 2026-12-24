package com.nayishuruaat.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nayishuruaat.app.ui.AppViewModel
import com.nayishuruaat.app.ui.screens.JourneyDetailScreen
import com.nayishuruaat.app.ui.screens.MainScreen
import com.nayishuruaat.app.ui.screens.OnboardingScreen
import com.nayishuruaat.app.ui.theme.NayiShuruaatTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: AppViewModel = viewModel()
            NayiShuruaatTheme(darkTheme = vm.darkTheme) {
                NayiShuruaatApp(vm)
            }
        }
    }
}

@Composable
fun NayiShuruaatApp(vm: AppViewModel) {
    var onboardingDone by rememberSaveable { mutableStateOf(vm.onboardingDone) }
    // 0 = koi detail screen khuli nahi hai
    var openJourneyId by rememberSaveable { mutableIntStateOf(0) }

    if (!onboardingDone) {
        OnboardingScreen(
            onFinish = {
                vm.finishOnboarding()
                onboardingDone = true
            }
        )
    } else {
        if (openJourneyId == 0) {
            MainScreen(vm = vm, onOpenJourney = { openJourneyId = it })
        } else {
            JourneyDetailScreen(
                journeyId = openJourneyId,
                vm = vm,
                onBack = { openJourneyId = 0 }
            )
        }
    }
}
