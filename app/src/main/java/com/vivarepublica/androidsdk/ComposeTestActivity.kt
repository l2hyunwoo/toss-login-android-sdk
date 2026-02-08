package com.vivarepublica.androidsdk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.vivarepublica.loginsdk.TossLoginController
import com.vivarepublica.loginsdk.TossLoginParams
import com.vivarepublica.loginsdk.compose.rememberIsTossLoginAvailable
import com.vivarepublica.loginsdk.compose.rememberTossLogin
import com.vivarepublica.loginsdk.model.TossLoginResult

class ComposeTestActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                tossLoginScreen(
                    appKey = getString(R.string.toss_alpha_api_key),
                )
            }
        }
    }
}

@Composable
private fun tossLoginScreen(appKey: String) {
    val context = LocalContext.current
    var resultText by remember { mutableStateOf("Not logged in") }

    val tossLogin = rememberTossLogin { result ->
        resultText = when (result) {
            is TossLoginResult.Success -> "Success: ${result.authCode}"
            is TossLoginResult.Error -> "Error: ${result.error.message}"
            is TossLoginResult.Cancelled -> "Cancelled"
        }
    }

    val isTossAvailable = rememberIsTossLoginAvailable()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = resultText,
            style = MaterialTheme.typography.bodyLarge,
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                tossLogin.launch(
                    TossLoginParams(appKey = appKey, loggingEnabled = true),
                )
            },
            enabled = isTossAvailable,
        ) {
            Text("토스로 로그인 (Compose)")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { TossLoginController.moveToPlayStore(context) },
        ) {
            Text("Play Store로 이동")
        }
    }
}
