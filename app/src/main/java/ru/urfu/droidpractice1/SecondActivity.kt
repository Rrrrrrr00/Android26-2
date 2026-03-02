package ru.urfu.droidpractice1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.addCallback
import ru.urfu.droidpractice1.databinding.ActivitySecondBinding

class SecondActivity : ComponentActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        binding.toolbar.title = "Рецепты печенья"

        binding.readCheckBox.isChecked = savedInstanceState?.getBoolean("isRead", false) ?: false

        onBackPressedDispatcher.addCallback(this) {
            finishWithResult()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("isRead", binding.readCheckBox.isChecked)
    }

    private fun finishWithResult() {
        val resultIntent = Intent().apply {
            putExtra("isRead", binding.readCheckBox.isChecked)
        }
        setResult(RESULT_OK, resultIntent)
        finish()
    }
}