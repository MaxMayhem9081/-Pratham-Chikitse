package com.example.prathamchikitse

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import com.example.prathamchikitse.data.EmergencyItem
import com.example.prathamchikitse.ui.screens.EmergencyDetailScreen
import com.example.prathamchikitse.ui.screens.EmergencyListScreen
import com.example.prathamchikitse.ui.screens.HospitalFinderScreen
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var currentLocale by remember { mutableStateOf(Locale.getDefault()) }
            
            val context = LocalContext.current
            
            // Create a configuration with the desired locale
            val localeConfig = remember(currentLocale) {
                val config = Configuration(context.resources.configuration)
                config.setLocale(currentLocale)
                config
            }

            // Create a context wrapper with the desired locale configuration
            val localeContext = remember(currentLocale) {
                context.createConfigurationContext(localeConfig)
            }

            // Update both LocalContext and LocalConfiguration to ensure all components use the new locale
            CompositionLocalProvider(
                LocalContext provides localeContext,
                LocalConfiguration provides localeConfig
            ) {
                MaterialTheme {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        var screenState by remember { mutableStateOf<Screen>(Screen.List) }

                        when (val state = screenState) {
                            is Screen.List -> {
                                EmergencyListScreen(
                                    onEmergencyClick = { emergency ->
                                        screenState = Screen.Detail(emergency)
                                    },
                                    onLanguageToggle = {
                                        val newLocale = if (currentLocale.language == "kn") {
                                            Locale.ENGLISH
                                        } else {
                                            Locale("kn", "IN")
                                        }
                                        currentLocale = newLocale
                                        Locale.setDefault(newLocale)
                                    },
                                    onHospitalClick = {
                                        screenState = Screen.HospitalFinder
                                    }
                                )
                            }
                            is Screen.Detail -> {
                                EmergencyDetailScreen(
                                    emergency = state.emergency,
                                    onBack = { screenState = Screen.List }
                                )
                            }
                            is Screen.HospitalFinder -> {
                                HospitalFinderScreen(
                                    onBack = { screenState = Screen.List }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

sealed class Screen {
    object List : Screen()
    data class Detail(val emergency: EmergencyItem) : Screen()
    object HospitalFinder : Screen()
}
