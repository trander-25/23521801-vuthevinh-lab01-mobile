package com.example.myfirst

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirst.ui.theme.*

sealed class NavItem(val route: String, val label: String, val emoji: String) {
    object Profile : NavItem("profile", "Profile", "👤")
    object Experiences : NavItem("experiences", "Experience", "📋")
    object Abilities : NavItem("abilities", "Skills", "⚡")
    object Projects : NavItem("projects", "Projects", "🚀")
    object Contact : NavItem("contact", "Contact", "✉️")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFirstTheme {
                CVApp()
            }
        }
    }
}

@Composable
fun CVApp() {
    var currentRoute by remember { mutableStateOf("profile") }

    val navItems = listOf(
        NavItem.Profile,
        NavItem.Experiences,
        NavItem.Abilities,
        NavItem.Projects,
        NavItem.Contact
    )

    Scaffold(
        containerColor = DarkBg,
        bottomBar = {
            CVBottomNav(
                items = navItems,
                currentRoute = currentRoute,
                onItemSelected = { currentRoute = it }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(DarkBg)
        ) {
            when (currentRoute) {
                "profile" -> ProfileScreen()
                "experiences" -> ExperiencesScreen()
                "abilities" -> AbilitiesScreen()
                "projects" -> ProjectsScreen()
                "contact" -> ContactScreen()
            }
        }
    }
}

@Composable
fun CVBottomNav(
    items: List<NavItem>,
    currentRoute: String,
    onItemSelected: (String) -> Unit
) {
    NavigationBar(
        containerColor = DarkSurface,
        tonalElevation = 0.dp,
        modifier = Modifier
            .shadow(elevation = 16.dp, spotColor = Color.Black.copy(alpha = 0.5f))
    ) {
        items.forEach { item ->
            val selected = currentRoute == item.route
            NavigationBarItem(
                selected = selected,
                onClick = { onItemSelected(item.route) },
                icon = {
                    Text(text = item.emoji, fontSize = if (selected) 22.sp else 18.sp)
                },
                label = {
                    Text(
                        text = item.label,
                        fontSize = 10.sp,
                        color = if (selected) Teal else TextMuted
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Teal,
                    unselectedIconColor = TextMuted,
                    indicatorColor = Teal.copy(alpha = 0.15f)
                )
            )
        }
    }
}