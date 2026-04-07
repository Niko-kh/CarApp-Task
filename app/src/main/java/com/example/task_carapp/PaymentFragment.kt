package com.example.task_carapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RadioButton
import android.widget.TextView
import androidx.fragment.app.Fragment

class PaymentFragment : Fragment(R.layout.fragment_payment) {
    private var basePrice: Double = 0.0
    private var shippingCost: Double = 0.0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Retrieve Data
        val carName = arguments?.getString("car_name") ?: "Unknown"
        basePrice = arguments?.getDouble("car_price") ?: 0.0

        // 2. Apply 5% Discount
        val discountedPrice = basePrice * 0.95

        // 3. UI References
        val tvTotal = view.findViewById<TextView>(R.id.tv_total)
        val btnPay = view.findViewById<Button>(R.id.btn_pay)
        val radioExpress = view.findViewById<RadioButton>(R.id.radio_express)
        val radioStandard = view.findViewById<RadioButton>(R.id.radio_standard)

        // Initial Calculation
        updateTotal(discountedPrice, tvTotal)

        // 4. Shipping Choice Logic
        radioExpress.setOnClickListener {
            shippingCost = 1700.0
            updateTotal(discountedPrice, tvTotal)
        }
        radioStandard.setOnClickListener {
            shippingCost = 0.0
            updateTotal(discountedPrice, tvTotal)
        }

        // 5. Navigate to Final Page
        btnPay.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, SuccessFragment())
                .commit()
        }
    }

    private fun updateTotal(price: Double, tvTotal: TextView) {
        val total = price + shippingCost
        tvTotal.text = "$${String.format("%,.0f", total)}"
    }
}