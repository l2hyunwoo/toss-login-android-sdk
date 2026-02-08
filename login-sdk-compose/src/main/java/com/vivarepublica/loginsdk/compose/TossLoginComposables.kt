package com.vivarepublica.loginsdk.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.vivarepublica.loginsdk.TossLoginController

/**
 * Check whether Toss Login is available on the current device.
 *
 * This checks if the Toss app is installed. The value is computed once
 * and remembered for the composition lifetime.
 *
 * @return true if the Toss app is installed and login is available.
 */
@Composable
fun rememberIsTossLoginAvailable(): Boolean {
    val context = LocalContext.current
    return remember { TossLoginController.isLoginAvailable(context) }
}
