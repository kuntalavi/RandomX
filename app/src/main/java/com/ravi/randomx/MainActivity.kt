package com.ravi.randomx

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.ravi.randomx.ui.screens.CoinScreen
import com.ravi.randomx.ui.screens.DiceScreen
import com.ravi.randomx.ui.screens.MagicBallScreen
import com.ravi.randomx.ui.screens.RouletteScreen
import com.ravi.randomx.ui.theme.RandomXTheme
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RandomXTheme {
                App()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    val navController = rememberNavController()
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry.value?.destination?.route
    val currentItem = navItemList.find { currentDestination == it.screen::class.qualifiedName }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "${currentItem?.label ?: ""} Mode")
                }
            )
        },
        bottomBar = {
            NavigationBar {
                navItemList.forEach { it ->
                    NavigationBarItem(
                        selected = it == currentItem,
                        onClick = {
                            navController.navigate(it.screen) {
                                popUpTo(navController.graph.startDestinationId) {
                                    inclusive = true
                                }
                                launchSingleTop = true
                            }
                        },
                        icon = {
                            Icon(
                                painter = painterResource(it.icon),
                                contentDescription = it.label,
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        label = { Text(text = it.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController,
            startDestination = Screens.Roulette,
            Modifier.padding(innerPadding)
        ) {
            composable<Screens.Roulette> {
                RouletteScreen()
            }
            composable<Screens.Coin> {
                CoinScreen()
            }
            composable<Screens.MagicBall> {
                MagicBallScreen()
            }
            composable<Screens.Dice> {
                DiceScreen()
            }
        }
    }
}

val navItemList = listOf(
    NavItem(Screens.Roulette, R.drawable.ic_roulette, "Roulette"),
    NavItem(Screens.Coin, R.drawable.ic_coin, "Coin"),
    NavItem(Screens.MagicBall, R.drawable.ic_magic_ball, "Magic Ball"),
    NavItem(Screens.Dice, R.drawable.ic_dice, "Dice")
)

data class NavItem(
    val screen: Screens,
    val icon: Int,
    val label: String
)

@Serializable
sealed class Screens() {
    @Serializable
    object Roulette : Screens()

    @Serializable
    object Coin : Screens()

    @Serializable
    object MagicBall : Screens()

    @Serializable
    object Dice : Screens()
}