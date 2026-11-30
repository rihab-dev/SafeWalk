package tn.isetr.safewalk

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import tn.isetr.safewalk.ui.ContactsScreen
import tn.isetr.safewalk.ui.GradientButton
import tn.isetr.safewalk.ui.HomeScreen
import tn.isetr.safewalk.ui.MapView
import tn.isetr.safewalk.ui.SafeCard
import tn.isetr.safewalk.ui.SafeColors
import tn.isetr.safewalk.ui.SettingsScreen
import tn.isetr.safewalk.ui.SosButton
import tn.isetr.safewalk.ui.theme.SafeWalkTheme
import tn.isetr.safewalk.viewmodel.LocationViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.ui.platform.LocalConfiguration

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SafeWalkTheme { MainScreen() } }
    }
}

@Composable
fun MainScreen() {
    var tab by remember { mutableIntStateOf(0) }

    val items = listOf(
        "Accueil" to Icons.Default.Home,
        "Contacts" to Icons.Default.Person,
        "Paramètres" to Icons.Default.Settings
    )

    Scaffold(
        containerColor = SafeColors.Ivory,
        bottomBar = {
            NavigationBar(containerColor = SafeColors.White, tonalElevation = 8.dp) {
                items.forEachIndexed { index, (label, icon) ->
                    NavigationBarItem(
                        selected = tab == index,
                        onClick = { tab = index },
                        icon = { Icon(icon, contentDescription = null) },
                        label = { Text(label) },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = SafeColors.Peach,
                            selectedIconColor = SafeColors.Plum,
                            selectedTextColor = SafeColors.Plum,
                            unselectedIconColor = SafeColors.TextSoft,
                            unselectedTextColor = SafeColors.TextSoft
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            when (tab) {
                0 -> HomeScreen(
                    onOpenContacts = { tab = 1 }
                )
                1 -> ContactsScreen()
                else -> SettingsScreen()
            }
        }
    }
}

