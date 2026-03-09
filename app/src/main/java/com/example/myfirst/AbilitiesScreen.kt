package com.example.myfirst

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirst.ui.theme.*

data class Skill(
    val name: String,
    val filledDots: Int,
    val totalDots: Int = 5,
    val color: Color = Teal
)

@Composable
fun AbilitiesScreen() {
    val scrollState = rememberScrollState()

    val skills = listOf(
        Skill("HTML / CSS", 3, color = AccentOrange),
        Skill("SQL", 4, color = AccentBlue),
        Skill("jQuery", 2, color = TealLight),
        Skill("JavaScript", 3, color = Teal),
        Skill("Object Oriented Programming", 4, color = AccentBlue),
        Skill("React", 2, color = AccentOrange)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        ScreenHeader(title = "Abilities")
        Spacer(modifier = Modifier.height(16.dp))

        // Skill level legend
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(10.dp))
                .background(DarkSurface)
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            LegendItem("●●○○○", "Beginner")
            LegendItem("●●●○○", "Intermediate")
            LegendItem("●●●●○", "Advanced")
            LegendItem("●●●●●", "Expert")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Skills
        CVCard(title = "Technical Skills") {
            skills.forEach { skill ->
                SkillRow(skill)
                Spacer(modifier = Modifier.height(14.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Soft skills
        CVCard(title = "Soft Skills") {
            val softSkills = listOf(
                "Problem Solving" to 4,
                "Teamwork & Collaboration" to 5,
                "Communication" to 4,
                "Time Management" to 4,
                "Adaptability" to 5
            )
            softSkills.forEach { (name, dots) ->
                SkillRow(Skill(name, dots, color = AccentBlue))
                Spacer(modifier = Modifier.height(14.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tools
        CVCard(title = "Tools & Technologies") {
            val tools = listOf(
                "Git & GitHub", "VS Code", "Android Studio", "Figma",
                "Jupyter Notebook", "Postman", "MySQL Workbench", "Docker"
            )
            FlowRow(tools)
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun SkillRow(skill: Skill) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = skill.name,
                color = TextPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                repeat(skill.totalDots) { index ->
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(androidx.compose.foundation.shape.CircleShape)
                            .background(
                                if (index < skill.filledDots) skill.color
                                else DarkCard
                            )
                            .then(
                                if (index >= skill.filledDots)
                                    Modifier.border(1.dp, DividerColor, androidx.compose.foundation.shape.CircleShape)
                                else Modifier
                            )
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        // Progress bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(DarkCard)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(skill.filledDots.toFloat() / skill.totalDots)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(skill.color)
            )
        }
    }
}

@Composable
fun LegendItem(dots: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = dots, color = Teal, fontSize = 10.sp)
        Text(text = label, color = TextMuted, fontSize = 9.sp)
    }
}

