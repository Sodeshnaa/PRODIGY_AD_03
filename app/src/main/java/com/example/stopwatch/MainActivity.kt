package com.example.stopwatch

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.stopwatch.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var milliseconds = 0
    private var seconds = 0
    private var minutes = 0

    private var isRunning = false

    private val handler = Handler(Looper.getMainLooper())

    private val runnable = object : Runnable {
        override fun run() {

            if (isRunning) {
                milliseconds++

                if (milliseconds == 100) {
                    milliseconds = 0
                    seconds++
                }

                if (seconds == 60) {
                    seconds = 0
                    minutes++
                }

                binding.tvTimer.text = formatTime(minutes, seconds, milliseconds)
            }

            handler.postDelayed(this, 10)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        handler.post(runnable)

        // Start Button
        binding.btnStart.setOnClickListener {
            isRunning = true

            // Disable start button after starting
            binding.btnStart.isEnabled = false
            binding.btnStart.alpha = 0.5f

            // Reset Pause button text
            binding.btnPauseResume.text = "Pause"
        }

        // Pause / Resume Button
        binding.btnPauseResume.setOnClickListener {

            if (binding.btnStart.isEnabled) {
                // If stopwatch not started yet, ignore pause
                return@setOnClickListener
            }

            isRunning = !isRunning

            if (isRunning) {
                binding.btnPauseResume.text = "Pause"
            } else {
                binding.btnPauseResume.text = "Resume"
            }
        }

        // Reset Button
        binding.btnReset.setOnClickListener {

            isRunning = false
            milliseconds = 0
            seconds = 0
            minutes = 0

            binding.tvTimer.text = "00:00:00"

            // Enable Start button again
            binding.btnStart.isEnabled = true
            binding.btnStart.alpha = 1f

            // Reset Pause button text
            binding.btnPauseResume.text = "Pause"
        }
    }

    private fun formatTime(m: Int, s: Int, ms: Int): String {
        return String.format("%02d:%02d:%02d", m, s, ms)
    }
}
