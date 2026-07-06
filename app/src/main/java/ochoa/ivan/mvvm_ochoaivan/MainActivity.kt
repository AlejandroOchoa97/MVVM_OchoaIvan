package ochoa.ivan.mvvm_ochoaivan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import ochoa.ivan.mvvm_ochoaivan.ui.screen.RegisterPokemonScreen
import ochoa.ivan.mvvm_ochoaivan.ui.theme.MVVM_OchoaIvanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVVM_OchoaIvanTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    RegisterPokemonScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
