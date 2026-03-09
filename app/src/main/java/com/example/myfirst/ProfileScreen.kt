package com.example.myfirst

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.myfirst.ui.theme.*

@Composable
fun ProfileScreen() {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .verticalScroll(scrollState)
    ) {
        // Header gradient banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(TealDark, DarkBg)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Vu The Vinh",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Aspiring Data Engineer & Full-Stack Developer",
                    fontSize = 13.sp,
                    color = TealLight,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "\"Passionate about transforming data into insights and building innovative solutions\"",
                    fontSize = 11.sp,
                    color = TextMuted,
                    fontStyle = FontStyle.Italic,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
            }
        }

        // Photo + Role badge
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box {
                    AsyncImage(
                        model = "file:///android_asset/wall02.jpg",
                        contentDescription = "Profile Photo",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(110.dp)
                            .clip(CircleShape)
                            .border(3.dp, Teal, CircleShape)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Teal.copy(alpha = 0.2f),
                    modifier = Modifier.border(1.dp, Teal, RoundedCornerShape(20.dp))
                ) {
                    Text(
                        text = "Software Engineer & Student",
                        color = Teal,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        HorizontalDivider(color = DividerColor, thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(modifier = Modifier.height(16.dp))

        // Quick Stats
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatCard("3+", "Projects")
            StatCard("1+", "Years Exp")
            StatCard("5+", "Technologies")
        }

        Spacer(modifier = Modifier.height(20.dp))

        // About Me
        CVCard(title = "About Me") {
            Text(
                text = "I am a dedicated Information Systems student with a strong passion for technology and data science. My journey in IT began with curiosity about how data can drive decision-making and create meaningful impact.",
                color = TextSecondary,
                fontSize = 14.sp,
                lineHeight = 22.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Currently pursuing my Bachelor's degree while gaining practical experience as a Software Engineer. I enjoy solving complex problems and learning new technologies that can help build better digital solutions.",
                color = TextSecondary,
                fontSize = 14.sp,
                lineHeight = 22.sp
            )

            Spacer(modifier = Modifier.height(12.dp))
            Text(text = "Interests & Hobbies", color = TextPrimary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(
                listOf("Data Science", "Web Development", "Machine Learning", "Photography", "Reading", "Gaming")
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Personal Details
        CVCard(title = "Personal Details") {
            DetailRow("Full Name", "Vu The Vinh")
            DetailRow("Age", "20 years old")
            DetailRow("Location", "Ho Chi Minh City, Vietnam")
            DetailRow("University", "UIT, VNU-HCM")
            DetailRow("Major", "Information Systems")
            DetailRow("Languages", "Vietnamese (Native), English (Fluent)")
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun StatCard(number: String, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(DarkSurface)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Text(text = number, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Teal)
        Text(text = label, fontSize = 11.sp, color = TextMuted, textAlign = TextAlign.Center)
    }
}

@Composable
fun CVCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(DarkSurface)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(20.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(Teal)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextPrimary)
        }
        Spacer(modifier = Modifier.height(12.dp))
        content()
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = TextMuted, fontSize = 13.sp, modifier = Modifier.weight(0.4f))
        Text(text = value, color = TextSecondary, fontSize = 13.sp, modifier = Modifier.weight(0.6f))
    }
    HorizontalDivider(color = DividerColor.copy(alpha = 0.4f), thickness = 0.5.dp)
}

@Composable
fun FlowRow(tags: List<String>) {
    val rows = tags.chunked(3)
    Column {
        rows.forEach { rowTags ->
            Row(modifier = Modifier.padding(bottom = 6.dp)) {
                rowTags.forEach { tag ->
                    Box(
                        modifier = Modifier
                            .padding(end = 6.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(TagBg)
                            .border(1.dp, Teal.copy(alpha = 0.4f), RoundedCornerShape(20.dp))
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(text = tag, color = TealLight, fontSize = 12.sp)
                    }
                }
            }
        }
    }
}


