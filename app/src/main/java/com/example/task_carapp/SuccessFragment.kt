package com.example.task_carapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class SuccessFragment : Fragment(R.layout.fragment_success) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<Button>(R.id.btn_go_first).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ShopFragment())
                .commit()
        }
    }
}