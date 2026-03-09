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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirst.ui.theme.*

data class Project(
    val name: String,
    val tech: String,
    val description: String,
    val githubUrl: String = "#",
    val gradientColors: List<Color> = listOf(TealDark, DarkCard)
)

@Composable
fun ProjectsScreen() {
    val scrollState = rememberScrollState()

    val projects = listOf(
        Project(
            name = "E-commerce Website",
            tech = "HTML, CSS, JavaScript, React",
            description = "A full-stack e-commerce website with user authentication, product catalog, shopping cart, and payment integration.",
            githubUrl = "https://github.com/trander",
            gradientColors = listOf(Color(0xFF1A4A6B), DarkCard)
        ),
        Project(
            name = "Data Analytics Dashboard",
            tech = "Python, Pandas, Matplotlib, Jupyter",
            description = "Interactive dashboard for visualizing sales data and generating business insights using statistical analysis.",
            githubUrl = "https://github.com/trander",
            gradientColors = listOf(Color(0xFF1A3D4B), DarkCard)
        ),
        Project(
            name = "Student Management System",
            tech = "Java, MySQL, JavaFX",
            description = "Desktop application for managing student records, grades, and attendance with role-based access control.",
            githubUrl = "https://github.com/trander",
            gradientColors = listOf(Color(0xFF3D2B1A), DarkCard)
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        ScreenHeader(title = "Projects")
        Spacer(modifier = Modifier.height(16.dp))

        projects.forEach { project ->
            ProjectCard(project)
            Spacer(modifier = Modifier.height(16.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
fun ProjectCard(project: Project) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(DarkSurface)
    ) {
        // Color gradient header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(
                    Brush.horizontalGradient(project.gradientColors)
                ),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = project.name[0].toString(),
                color = TextPrimary.copy(alpha = 0.15f),
                fontSize = 80.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier.padding(start = 16.dp)
            )
            Text(
                text = project.name,
                color = TextPrimary,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        Column(modifier = Modifier.padding(16.dp)) {
            // Tech stack
            Row(modifier = Modifier.padding(bottom = 8.dp)) {
                project.tech.split(", ").forEach { tech ->
                    Box(
                        modifier = Modifier
                            .padding(end = 6.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(TagBg)
                            .border(1.dp, Teal.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(text = tech, color = TealLight, fontSize = 11.sp)
                    }
                }
            }

            Text(
                text = project.description,
                color = TextSecondary,
                fontSize = 13.sp,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                OutlinedButton(
                    onClick = { /* open GitHub */ },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Teal),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Teal),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    modifier = Modifier.height(34.dp)
                ) {
                    Text(text = "GitHub", fontSize = 13.sp)
                }
            }
        }
    }
}

