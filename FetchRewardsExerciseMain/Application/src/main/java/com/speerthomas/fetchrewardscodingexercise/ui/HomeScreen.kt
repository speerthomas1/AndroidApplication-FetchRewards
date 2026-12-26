package com.speerthomas.fetchrewardscodingexercise.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.speerthomas.fetchrewardscodingexercise.R
import com.speerthomas.fetchrewardscodingexercise.ui.theme.FetchRewardsTheme

/** The start screen: the logo above a button that opens the list. */
@Composable
fun HomeScreen(
    onFetchClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // The logo image has an opaque white background. Rounding its corners makes
            // it read as a tile on the dark theme; on the white light theme it blends in.
            Image(
                painter = painterResource(R.drawable.fetch_rewards),
                contentDescription = stringResource(R.string.logo_description),
                modifier = Modifier
                    .size(160.dp)
                    .clip(RoundedCornerShape(24.dp)),
            )
            Spacer(Modifier.height(32.dp))
            Button(onClick = onFetchClick) {
                Text(stringResource(R.string.fetch_rewards))
                Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                Icon(
                    painter = painterResource(R.drawable.ic_paw),
                    contentDescription = null,
                    modifier = Modifier.size(ButtonDefaults.IconSize),
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    FetchRewardsTheme {
        HomeScreen(onFetchClick = {})
    }
}
