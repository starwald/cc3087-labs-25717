package gt.uvg.laboratorio05

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import gt.uvg.laboratorio05.data.articles
import gt.uvg.laboratorio05.ui.screens.MediumScreen
import gt.uvg.laboratorio05.ui.theme.Laboratorio05Theme
import android.util.Log

class MainActivity : ComponentActivity() {
    companion object {
        private const val TAG = "Lab06-25717"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        enableEdgeToEdge()
        setContent {
            Laboratorio05Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MediumScreen(
                        articles = articles,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }


}

