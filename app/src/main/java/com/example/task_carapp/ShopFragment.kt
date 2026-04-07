package com.example.task_carapp

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment

class ShopFragment : Fragment(R.layout.fragment_shop) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Car Selection Logic
        view.findViewById<View>(R.id.card_bmw).setOnClickListener {
            navigateToPayment("BMW M3", 38000.0)
        }
        view.findViewById<View>(R.id.card_mercedes).setOnClickListener {
            navigateToPayment("Mercedes-Benz CLA", 46400.0)
        }
        view.findViewById<View>(R.id.card_porsche).setOnClickListener {
            navigateToPayment("Porsche 911 GT3 RS", 189000.0)
        }
        view.findViewById<View>(R.id.card_ferrari).setOnClickListener {
            navigateToPayment("Ferrari 488 Spider", 260000.0)
        }
    }

    private fun navigateToPayment(name: String, price: Double) {
        val bundle = Bundle().apply {
            putString("car_name", name)
            putDouble("car_price", price)
        }

        val paymentFragment = PaymentFragment()
        paymentFragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, paymentFragment)
            .addToBackStack(null)
            .commit()
    }
}