package com.example.splashscreen

import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class SplashScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Keeps the splash screen full-screen
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )

        setContentView(R.layout.activity_splash_screen)

        // Show FirstFragment initially when SplashScreen first opens
        if (savedInstanceState == null) {
            openFragment(FirstFragment())
        }

        // Activity buttons to switch between the two fragments
        findViewById<Button>(R.id.btn_frag_one).setOnClickListener {
            openFragment(FirstFragment())
        }

        findViewById<Button>(R.id.btn_frag_two).setOnClickListener {
            openFragment(SecondFragment())
        }
    }

    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.splash_fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}