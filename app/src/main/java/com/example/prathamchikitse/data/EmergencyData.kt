package com.example.prathamchikitse.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.prathamchikitse.R

data class EmergencyStep(
    val actionResId: Int,
    val dosResId: Int,
    val dontsResId: Int,
    val imageResId: Int? = null
)

data class EmergencyItem(
    val id: String,
    val titleResId: Int,
    val icon: ImageVector,
    val steps: List<EmergencyStep>
)

object EmergencyProvider {
    val emergencies = listOf(
        EmergencyItem("snake_bite", R.string.snake_bite, Icons.Default.BugReport, listOf(
            EmergencyStep(R.string.snake_step1, R.string.snake_do1, R.string.snake_dont1),
            EmergencyStep(R.string.snake_step2, R.string.snake_do2, R.string.snake_dont2)
        )),
        EmergencyItem("heart_attack", R.string.heart_attack, Icons.Default.Favorite, listOf(
            EmergencyStep(R.string.heart_step1, R.string.heart_do1, R.string.heart_dont1)
        )),
        EmergencyItem("fracture", R.string.fracture, Icons.Default.PersonalInjury, listOf(
            EmergencyStep(R.string.fracture_step1, R.string.fracture_do1, R.string.fracture_dont1)
        )),
        EmergencyItem("choking", R.string.choking, Icons.Default.Warning, listOf(
            EmergencyStep(R.string.choking_step1, R.string.choking_do1, R.string.choking_dont1),
            EmergencyStep(R.string.choking_step2, R.string.choking_do2, R.string.choking_dont2)
        )),
        EmergencyItem("burn", R.string.burns, Icons.Default.Whatshot, listOf(
            EmergencyStep(R.string.burn_step1, R.string.burn_do1, R.string.burn_dont1)
        )),
        EmergencyItem("poisoning", R.string.poisoning, Icons.Default.Science, listOf(
            EmergencyStep(R.string.poison_step1, R.string.poison_do1, R.string.poison_dont1)
        )),
        EmergencyItem("bleeding", R.string.severe_bleeding, Icons.Default.Bloodtype, listOf(
            EmergencyStep(R.string.bleed_step1, R.string.bleed_do1, R.string.bleed_dont1)
        )),
        EmergencyItem("unconscious", R.string.unconsciousness, Icons.Default.Hotel, listOf(
            EmergencyStep(R.string.unconscious_step1, R.string.unconscious_do1, R.string.unconscious_dont1)
        )),
        EmergencyItem("seizure", R.string.seizure, Icons.Default.Psychology, listOf(
            EmergencyStep(R.string.seizure_step1, R.string.seizure_do1, R.string.seizure_dont1)
        )),
        EmergencyItem("allergy", R.string.allergic_reaction, Icons.Default.Vaccines, listOf(
            EmergencyStep(R.string.allergy_step1, R.string.allergy_do1, R.string.allergy_dont1)
        )),
        EmergencyItem("electrocution", R.string.electrocution, Icons.Default.FlashOn, listOf(
            EmergencyStep(R.string.electro_step1, R.string.electro_do1, R.string.electro_dont1)
        )),
        EmergencyItem("drowning", R.string.drowning, Icons.Default.Waves, listOf(
            EmergencyStep(R.string.drown_step1, R.string.drown_do1, R.string.drown_dont1)
        )),
        EmergencyItem("hypothermia", R.string.hypothermia, Icons.Default.AcUnit, listOf(
            EmergencyStep(R.string.hypo_step1, R.string.hypo_do1, R.string.hypo_dont1)
        )),
        EmergencyItem("heat_stroke", R.string.heat_stroke, Icons.Default.WbSunny, listOf(
            EmergencyStep(R.string.heat_step1, R.string.heat_do1, R.string.heat_dont1)
        )),
        EmergencyItem("eye_injury", R.string.eye_injury, Icons.Default.Visibility, listOf(
            EmergencyStep(R.string.eye_step1, R.string.eye_do1, R.string.eye_dont1)
        )),
        EmergencyItem("head_injury", R.string.head_injury, Icons.Default.Face, listOf(
            EmergencyStep(R.string.head_step1, R.string.head_do1, R.string.head_dont1)
        )),
        EmergencyItem("chest_injury", R.string.chest_injury, Icons.Default.Accessibility, listOf(
            EmergencyStep(R.string.chest_step1, R.string.chest_do1, R.string.chest_dont1)
        )),
        EmergencyItem("abdominal_injury", R.string.abdominal_injury, Icons.Default.AccessibilityNew, listOf(
            EmergencyStep(R.string.abd_step1, R.string.abd_do1, R.string.abd_dont1)
        )),
        EmergencyItem("shock", R.string.shock, Icons.Default.Bolt, listOf(
            EmergencyStep(R.string.shock_step1, R.string.shock_do1, R.string.shock_dont1)
        )),
        EmergencyItem("asthma", R.string.asthma_attack, Icons.Default.Air, listOf(
            EmergencyStep(R.string.asthma_step1, R.string.asthma_do1, R.string.asthma_dont1)
        ))
    )
}
