package com.vivarepublica.loginsdk.compose

import androidx.activity.compose.ManagedActivityResultLauncher
import androidx.compose.runtime.Stable
import com.vivarepublica.loginsdk.TossLoginParams
import com.vivarepublica.loginsdk.model.TossLoginResult

/**
 * State holder for Toss Login integration in Compose.
 *
 * Created via [rememberTossLogin]. Provides [launch] to initiate login
 * and [result] to observe the login outcome.
 *
 * Note: [result] is updated during recomposition of the composable
 * that called [rememberTossLogin].
 */
@Stable
class TossLoginState internal constructor(
    private val launcher: ManagedActivityResultLauncher<TossLoginParams, TossLoginResult>,
    private val onResultChanged: (TossLoginResult?) -> Unit,
) {
    /**
     * The most recent login result, or null if no login has been attempted.
     *
     * This value is updated during recomposition of the composable
     * that called [rememberTossLogin].
     */
    var result: TossLoginResult? = null
        internal set

    /**
     * Launch the Toss Login flow.
     *
     * @param params Login parameters including appKey and optional policy.
     */
    fun launch(params: TossLoginParams) {
        launcher.launch(params)
    }

    /**
     * Clear the current result, resetting state to null.
     */
    fun clearResult() {
        result = null
        onResultChanged(null)
    }
}
