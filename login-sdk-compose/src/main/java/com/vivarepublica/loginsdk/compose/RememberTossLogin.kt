package com.vivarepublica.loginsdk.compose

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.vivarepublica.loginsdk.TossLoginContract
import com.vivarepublica.loginsdk.model.TossLoginResult

/**
 * Remember a [TossLoginState] that manages the Toss Login flow.
 *
 * Usage:
 * ```kotlin
 * @Composable
 * fun LoginScreen(appKey: String) {
 *     val tossLogin = rememberTossLogin { result ->
 *         when (result) {
 *             is TossLoginResult.Success -> { /* handle auth code */ }
 *             is TossLoginResult.Error -> { /* handle error */ }
 *             is TossLoginResult.Cancelled -> { /* handle cancellation */ }
 *         }
 *     }
 *
 *     Button(onClick = { tossLogin.launch(TossLoginParams(appKey = appKey)) }) {
 *         Text("토스로 로그인")
 *     }
 * }
 * ```
 *
 * @param onResult Callback invoked when a login result is received.
 * @return A [TossLoginState] for launching login and observing results.
 */
@Composable
fun rememberTossLogin(
    onResult: ((TossLoginResult) -> Unit)? = null,
): TossLoginState {
    var loginResult by remember { mutableStateOf<TossLoginResult?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = TossLoginContract(),
    ) { result ->
        loginResult = result
        onResult?.invoke(result)
    }

    val state = remember(launcher) {
        TossLoginState(
            launcher = launcher,
            onResultChanged = { loginResult = it },
        )
    }

    state.result = loginResult

    return state
}
