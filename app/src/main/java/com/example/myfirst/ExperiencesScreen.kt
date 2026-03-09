package com.example.myfirst

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import com.example.myfirst.ui.theme.Teal
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirst.ui.theme.*

data class TimelineItem(
    val category: String,
    val period: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val highlights: List<String> = emptyList(),
    val accentColor: androidx.compose.ui.graphics.Color = Teal
)

@Composable
fun ExperiencesScreen() {
    val scrollState = rememberScrollState()

    val items = listOf(
        TimelineItem(
            category = "Education",
            period = "Apr 2023 – Jun 2027",
            title = "University of Information Technology, VNU-HCM",
            subtitle = "Bachelor of Information Systems",
            description = "Comprehensive education focusing on system design, web development, and data analysis. Specialized coursework in OOP, database management, and data science.",
            highlights = listOf(
                "GPA: 3.7 / 4.0",
                "Relevant Coursework: Data Structures, Web Development, Database Systems",
                "Member of IT Student Association"
            ),
            accentColor = AccentBlue
        ),
        TimelineItem(
            category = "Work Experience",
            period = "Sep 2023 – Present",
            title = "Facebook (Meta) – Fresher Software Engineer",
            subtitle = "Full-time Position",
            description = "Working as a junior software engineer in the web development team, contributing to UI improvements and backend optimization projects.",
            highlights = listOf(
                "Developed responsive web components using React and TypeScript",
                "Collaborated with cross-functional teams on product features",
                "Implemented automated testing, improving code quality by 25%",
                "Participated in code reviews and agile development processes"
            ),
            accentColor = Teal
        ),
        TimelineItem(
            category = "Internship",
            period = "Jun 2023 – Aug 2023",
            title = "TechCorp Solutions – Web Development Intern",
            subtitle = "Summer Internship",
            description = "Gained hands-on experience in full-stack web development, working on client projects and learning industry best practices.",
            highlights = listOf(
                "Built 3 client websites using HTML, CSS, and JavaScript",
                "Learned version control with Git and project management tools",
                "Received excellent performance review"
            ),
            accentColor = AccentOrange
        ),
        TimelineItem(
            category = "Certification",
            period = "Jan 2023",
            title = "Google Data Analytics Professional Certificate",
            subtitle = "Online Certification",
            description = "Comprehensive program covering data analysis techniques, visualization tools, and statistical methods for business decision-making.",
            accentColor = TealLight
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        ScreenHeader(title = "Experiences")
        Spacer(modifier = Modifier.height(16.dp))

        items.forEachIndexed { index, item ->
            Row(modifier = Modifier.fillMaxWidth()) {
                // Timeline column
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.width(32.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(listOf(item.accentColor, item.accentColor.copy(alpha = 0.4f)))
                            )
                    )
                    if (index < items.lastIndex) {
                        Box(
                            modifier = Modifier
                                .width(2.dp)
                                .defaultMinSize(minHeight = 8.dp)
                                .weight(1f)
                                .background(
                                    Brush.verticalGradient(
                                        listOf(item.accentColor.copy(alpha = 0.6f), DividerColor)
                                    )
                                )
                        )
                    }
                }

                // Content
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp)
                        .padding(bottom = if (index < items.lastIndex) 20.dp else 0.dp)
                ) {
                    // Category badge
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(item.accentColor.copy(alpha = 0.15f))
                            .padding(horizontal = 10.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = item.category,
                            color = item.accentColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = item.period, color = TextMuted, fontSize = 11.sp)
                    Spacer(modifier = Modifier.height(4.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(DarkSurface)
                            .padding(14.dp)
                    ) {
                        Text(text = item.title, color = TextPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = item.subtitle, color = item.accentColor, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = item.description, color = TextSecondary, fontSize = 13.sp, lineHeight = 20.sp)

                        if (item.highlights.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            item.highlights.forEach { highlight ->
                                Row(modifier = Modifier.padding(vertical = 2.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .padding(top = 7.dp, end = 6.dp)
                                            .size(5.dp)
                                            .clip(CircleShape)
                                            .background(item.accentColor)
                                    )
                                    Text(text = highlight, color = TextSecondary, fontSize = 12.sp, lineHeight = 18.sp)
                                }
                            }
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}


