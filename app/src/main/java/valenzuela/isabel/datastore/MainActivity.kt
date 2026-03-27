package valenzuela.isabel.datastore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import valenzuela.isabel.datastore.data.DataStoreManager
import valenzuela.isabel.datastore.ui.screens.MainScreen
import valenzuela.isabel.datastore.ui.theme.DataStoreTheme
import valenzuela.isabel.datastore.viewModel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DataStoreTheme {
                MainScreen(AuthViewModel(DataStoreManager(LocalContext.current)))
            }
        }
    }
}