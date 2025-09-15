package com.example.diologue

import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.diologue.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        Log.d("state_cycle", "onCreate called")


        binding.btn.setOnClickListener {
            val builder = AlertDialog.Builder(this)

            builder.setTitle("Alert")
            builder.setMessage("This is an alert dialog.")
            builder.setIcon(android.R.drawable.ic_dialog_alert)
            builder.setPositiveButton("OK") { dialog, which ->
                val intent = android.content.Intent(this, SecondActivity::class.java)
                startActivity(intent)
                dialog.dismiss()
            }
            builder.setNegativeButton("Cancel") { dialog, which ->
                dialog.dismiss()
            }
            builder.show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?, persistentState: PersistableBundle?) {
        super.onCreate(savedInstanceState, persistentState)
        Log.d("state_cycle", "onCreate called")

    }

    override fun onResume() {
        super.onResume()
        Log.d("state_cycle", "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d("state_cycle", "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d("state_cycle", "onStop called")
    }

    override fun onStart() {
        super.onStart()
        Log.d("state_cycle", "onStart called")
    }
    override fun onDestroy() {
        super.onDestroy()
        Log.d("state_cycle", "onDestroy called")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("state_cycle", "onRestart called")
    }

}