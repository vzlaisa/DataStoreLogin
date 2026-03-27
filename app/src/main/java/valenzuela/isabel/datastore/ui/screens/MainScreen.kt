package valenzuela.isabel.datastore.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import valenzuela.isabel.datastore.viewModel.AuthViewModel

@Composable
fun MainScreen(viewModel: AuthViewModel) {
    val isLoggedIn by viewModel.isLoggedIn.collectAsState()

    if (isLoggedIn) {
        HomeScreen({
            viewModel.logout()
        })
    } else {
        LoginScreen(viewModel)
    }
}