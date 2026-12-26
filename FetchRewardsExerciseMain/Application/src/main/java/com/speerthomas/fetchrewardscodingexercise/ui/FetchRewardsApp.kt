package com.speerthomas.fetchrewardscodingexercise.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.lifecycle.compose.dropUnlessResumed
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.speerthomas.fetchrewardscodingexercise.FetchRewardsViewModel
import kotlinx.serialization.Serializable

// Navigation 3 route keys. They are serializable so the back stack survives rotation
// and process death.

/** The start screen: the logo and the "Fetch Rewards" button. */
@Serializable
private data object Home : NavKey

/** The list of fetched items. */
@Serializable
private data object RewardsList : NavKey

/**
 * Root of the UI: owns the back stack and maps each route to its screen.
 *
 * The view model is created here, outside the individual screens, so both of them
 * share one instance for as long as the activity lives.
 */
@Composable
fun FetchRewardsApp(viewModel: FetchRewardsViewModel = viewModel()) {
    val backStack = rememberNavBackStack(Home)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Home> {
                // dropUnlessResumed ignores a second tap that lands during the transition.
                HomeScreen(onFetchClick = dropUnlessResumed { backStack.add(RewardsList) })
            }
            entry<RewardsList> {
                // null until the first response arrives.
                val rewards by viewModel.fetchRewardsItemList.observeAsState()

                // Load (or refresh) the list every time this screen is opened.
                LaunchedEffect(Unit) { viewModel.fetchItems() }

                RewardsListScreen(
                    rewards = rewards,
                    onBack = dropUnlessResumed { backStack.removeLastOrNull() },
                )
            }
        },
    )
}
