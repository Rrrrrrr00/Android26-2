package ru.urfu.droidpractice1

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import ru.urfu.droidpractice1.content.MainActivityScreen
import androidx.compose.runtime.mutableStateOf

class MainActivity : ComponentActivity() {
    private val tag = "MainActivity"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(tag, "onCreate called")

        val isSecondArticleRead = mutableStateOf(false)

        val getResult = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == RESULT_OK) {
                val isRead = result.data?.getBooleanExtra("isRead", false) ?: false
                Log.d(tag, "Получен результат из SecondActivity: прочитано = $isRead")

                isSecondArticleRead.value = isRead
            }
        }

        setContent {
            MainActivityScreen(
                onNavigateToSecond = {
                    val intent = Intent(this, SecondActivity::class.java)
                    getResult.launch(intent)
                },
                isSecondArticleRead = isSecondArticleRead.value
            )
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(tag, "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(tag, "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(tag, "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(tag, "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(tag, "onDestroy called")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(tag, "onRestart called")
    }
}