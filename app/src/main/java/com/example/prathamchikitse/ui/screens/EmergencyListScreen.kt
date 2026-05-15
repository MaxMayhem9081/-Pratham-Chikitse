package com.example.prathamchikitse.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.prathamchikitse.R
import com.example.prathamchikitse.data.EmergencyItem
import com.example.prathamchikitse.data.EmergencyProvider

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmergencyListScreen(
    onEmergencyClick: (EmergencyItem) -> Unit,
    onLanguageToggle: () -> Unit,
    onHospitalClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        stringResource(id = R.string.app_name),
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    ) 
                },
                actions = {
                    IconButton(onClick = onLanguageToggle) {
                        Icon(
                            Icons.Default.Language, 
                            contentDescription = stringResource(R.string.change_language), 
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFB71C1C),
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onHospitalClick,
                containerColor = Color(0xFF1B5E20),
                contentColor = Color.White,
                icon = { Icon(Icons.Default.LocalHospital, contentDescription = null) },
                text = { Text(stringResource(R.string.nearby_hospitals)) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFF5F5F5))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFB71C1C))
                    .padding(bottom = 16.dp, start = 16.dp, end = 16.dp)
            ) {
                Text(
                    stringResource(id = R.string.emergency_prompt),
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Medium
                )
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(EmergencyProvider.emergencies) { emergency ->
                    EmergencyTile(
                        emergency = emergency,
                        onClick = { onEmergencyClick(emergency) }
                    )
                }
            }
        }
    }
}

@Composable
fun EmergencyTile(emergency: EmergencyItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .aspectRatio(1f)
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = emergency.icon,
                contentDescription = null,
                modifier = Modifier.size(64.dp),
                tint = Color(0xFFB71C1C)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(id = emergency.titleResId),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    lineHeight = 20.sp
                ),
                textAlign = TextAlign.Center,
                color = Color.Black
            )
        }
    }
}
