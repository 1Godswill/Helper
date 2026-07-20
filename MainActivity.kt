package com.ststephens.finance

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.*
import com.ststephens.finance.ui.*

private data class NavItem(val route: String, val label: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

private val navItems = listOf(
    NavItem("dashboard", "Dashboard", Icons.Filled.Home),
    NavItem("students", "Students", Icons.Filled.Person),
    NavItem("fees", "Fee Setup", Icons.Filled.AttachMoney),
    NavItem("settings", "Lists", Icons.Filled.List)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                val vm: SchoolViewModel = viewModel()

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            val backStackEntry by navController.currentBackStackEntryAsState()
                            val currentDestination = backStackEntry?.destination
                            navItems.forEach { item ->
                                NavigationBarItem(
                                    icon = { Icon(item.icon, contentDescription = item.label) },
                                    label = { Text(item.label) },
                                    selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                                    onClick = {
                                        navController.navigate(item.route) {
                                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                )
                            }
                        }
                    }
                ) { padding ->
                    NavHost(
                        navController = navController,
                        startDestination = "dashboard",
                        modifier = Modifier.padding(padding)
                    ) {
                        composable("dashboard") { DashboardScreen(vm) }
                        composable("students") { StudentListScreen(vm, navController) }
                        composable(
                            "studentEdit/{studentId}"
                        ) { backStackEntry ->
                            val id = backStackEntry.arguments?.getString("studentId")?.toLongOrNull() ?: 0L
                            StudentEditScreen(vm, id, navController)
                        }
                        composable("fees") { FeeStructureScreen(vm) }
                        composable("settings") { ListsSettingsScreen(vm) }
                    }
                }
            }
        }
    }
}
