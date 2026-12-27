package com.speerthomas.fetchrewardscodingexercise.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.speerthomas.fetchrewardscodingexercise.R
import com.speerthomas.fetchrewardscodingexercise.model.FetchRewardsItem
import com.speerthomas.fetchrewardscodingexercise.ui.theme.FetchRewardsTheme

/**
 * The list of fetched items. The repository has already filtered and sorted them.
 *
 * @param rewards the items to show, or null while the first response is still loading
 * @param onBack called when the back arrow in the top bar is tapped
 */
// TopAppBar was experimental before Material 3 1.5; the opt-in keeps older versions compiling.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RewardsListScreen(
    rewards: List<FetchRewardsItem>?,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.fetch_rewards)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = stringResource(R.string.navigate_back),
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            if (rewards == null) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    items(rewards) { item ->
                        RewardsItemCard(
                            item = item,
                            onClick = {
                                val message = context.getString(R.string.item_clicked, item.id)
                                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                            },
                        )
                    }
                }
            }
        }
    }
}

/** One row of the list: the list ID on the left and the item name on the right. */
@Composable
private fun RewardsItemCard(
    item: FetchRewardsItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(R.string.list_id_label, item.listId),
                style = MaterialTheme.typography.titleMedium,
            )
            Text(
                text = stringResource(R.string.name_label, item.name),
                style = MaterialTheme.typography.titleMedium,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RewardsListScreenPreview() {
    FetchRewardsTheme {
        RewardsListScreen(
            rewards = listOf(
                FetchRewardsItem(id = "684", listId = "1", name = "Item 684"),
                FetchRewardsItem(id = "276", listId = "1", name = "Item 276"),
                FetchRewardsItem(id = "808", listId = "4", name = "Item 808"),
            ),
            onBack = {},
        )
    }
}
