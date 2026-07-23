package com.ahbtma.optimizer.ui.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.ahbtma.optimizer.R
import com.ahbtma.optimizer.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        // Splash screen
        installSplashScreen()
        
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    // Load Home Fragment
                    true
                }
                R.id.nav_memory -> {
                    // Load Memory Fragment
                    true
                }
                R.id.nav_battery -> {
                    // Load Battery Fragment
                    true
                }
                R.id.nav_storage -> {
                    // Load Storage Fragment
                    true
                }
                R.id.nav_settings -> {
                    // Load Settings Fragment
                    true
                }
                else -> false
            }
        }
    }
}
