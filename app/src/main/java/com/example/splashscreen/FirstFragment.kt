package com.example.splashscreen

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class FirstFragment : Fragment(R.layout.fragment_first) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.btn_go_second).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.splash_fragment_container, SecondFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}