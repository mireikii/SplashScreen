package com.example.splashscreen

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class SecondFragment : Fragment(R.layout.fragment_second) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.btn_back_first).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.splash_fragment_container, FirstFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}