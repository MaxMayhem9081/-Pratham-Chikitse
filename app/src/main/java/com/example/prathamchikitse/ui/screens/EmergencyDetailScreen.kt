package com.example.prathamchikitse.ui.screens

import android.content.Intent
import android.net.Uri
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prathamchikitse.R
import com.example.prathamchikitse.data.EmergencyItem
import java.util.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun EmergencyDetailScreen(emergency: EmergencyItem, onBack: () -> Unit) {
    val context = LocalContext.current
    var tts: TextToSpeech? by remember { mutableStateOf(null) }
    val pagerState = rememberPagerState(pageCount = { emergency.steps.size })
    val scope = rememberCoroutineScope()

    DisposableEffect(Unit) {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                // Force TTS language to match current locale
                val currentLocale = context.resources.configuration.locales[0]
                tts?.language = currentLocale
            }
        }
        onDispose {
            tts?.stop()
            tts?.shutdown()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(emergency.titleResId), fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
                    }
                },
                actions = {
                    val currentStep = emergency.steps[pagerState.currentPage]
                    val speechText = stringResource(currentStep.actionResId) + ". " +
                            stringResource(R.string.dos_label) + ". " + stringResource(currentStep.dosResId) + ". " +
                            stringResource(R.string.donts_label) + ". " + stringResource(currentStep.dontsResId)
                    
                    IconButton(onClick = { 
                        tts?.speak(speechText, TextToSpeech.QUEUE_FLUSH, null, null) 
                    }) {
                        Icon(Icons.Default.PlayArrow, contentDescription = stringResource(R.string.listen))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFB71C1C), // Deep Red
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    val gmmIntentUri = Uri.parse("geo:0,0?q=hospitals")
                    val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                    mapIntent.setPackage("com.google.android.apps.maps")
                    context.startActivity(mapIntent)
                },
                containerColor = Color(0xFF1B5E20), // Deep Green
                contentColor = Color.White
            ) {
                Icon(Icons.Default.LocationOn, contentDescription = stringResource(R.string.nearby_hospitals))
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            // Step Indicator
            LinearProgressIndicator(
                progress = (pagerState.currentPage + 1).toFloat() / emergency.steps.size,
                modifier = Modifier.fillMaxWidth().height(8.dp),
                color = Color(0xFFB71C1C),
                trackColor = Color.LightGray
            )

            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                pageSpacing = 16.dp
            ) { pageIndex ->
                val step = emergency.steps[pageIndex]
                Card(
                    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            text = stringResource(R.string.step_format, pageIndex + 1),
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text(
                            text = stringResource(step.actionResId),
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                lineHeight = 32.sp
                            ),
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(32.dp))

                        // Do's section
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFE8F5E9), RoundedCornerShape(8.dp))
                                .padding(16.dp)
                        ) {
                            Column {
                                Text(
                                    stringResource(R.string.dos_label),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color(0xFF2E7D32),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    stringResource(step.dosResId),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.Black
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Don'ts section
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFFFEBEE), RoundedCornerShape(8.dp))
                                .padding(16.dp)
                        ) {
                            Column {
                                Text(
                                    stringResource(R.string.donts_label),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color(0xFFC62828),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    stringResource(step.dontsResId),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.Black
                                )
                            }
                        }
                    }
                }
            }
            
            // Call 108 Button at bottom
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:108"))
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth().padding(16.dp).height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB71C1C)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(stringResource(R.string.call_emergency), fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }
        }
    }
}
