package com.speerthomas.fetchrewardscodingexercise

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.speerthomas.fetchrewardscodingexercise.ui.FetchRewardsApp
import com.speerthomas.fetchrewardscodingexercise.ui.theme.FetchRewardsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Android 15+ always draws apps edge-to-edge; opting in here makes older versions match.
        // The Scaffold on each screen keeps the content clear of the system bars.
        enableEdgeToEdge()

        setContent {
            FetchRewardsTheme {
                FetchRewardsApp()
            }
        }
    }
}
