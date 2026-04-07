package com.azores_jc

import android.content.Intent
import android.os.Bundle
import android.graphics.Color
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class Mainpage2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        supportActionBar?.hide()
        setContentView(R.layout.activity_mainpage2)

        setAppName()

        // Category Cards
        val cardHotCoffee = findViewById<CardView>(R.id.cardHotCoffee)
        val cardIcedCoffee = findViewById<CardView>(R.id.cardIcedCoffee)
        val cardMilkTea = findViewById<CardView>(R.id.cardMilkTea)
        val cardFrappe = findViewById<CardView>(R.id.cardFrappe)

        // Bottom Navigation
        val navHome = findViewById<LinearLayout>(R.id.navHome)
        val navMenu = findViewById<LinearLayout>(R.id.navMenu)
        val navOrders = findViewById<LinearLayout>(R.id.navOrders)
        val navAccount = findViewById<LinearLayout>(R.id.navAccount)

        // Card Click Listeners — each goes to its own Activity
        cardHotCoffee.setOnClickListener {
            startActivity(Intent(this, ItemsActivity::class.java))
        }

        cardIcedCoffee.setOnClickListener {
            startActivity(Intent(this, IcedCoffeeActivity::class.java))
        }

        cardMilkTea.setOnClickListener {
            startActivity(Intent(this, MilkTeaActivity::class.java))
        }

        cardFrappe.setOnClickListener {
            startActivity(Intent(this, FrappeActivity::class.java))
        }

        // Bottom Navigation Click Listeners
        navHome.setOnClickListener {
            startActivity(Intent(this, Mainpage::class.java))
            finish()
        }

        navMenu.setOnClickListener {
            // Already on Menu page, do nothing
        }

        navOrders.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        navAccount.setOnClickListener {
            startActivity(Intent(this, AccountActivity::class.java))
        }
    }

    private fun setAppName() {
        val appName = findViewById<TextView>(R.id.appName)
        val text = "COFF AL."
        val spannableString = SpannableString(text)

        // Orange for "COFF"
        spannableString.setSpan(
            ForegroundColorSpan(Color.parseColor("#FF9800")),
            0, 4,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        // White for " AL."
        spannableString.setSpan(
            ForegroundColorSpan(Color.parseColor("#FFFFFF")),
            4, 8,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )

        appName.text = spannableString
    }
    override fun onResume() {
        super.onResume()
        setupCartBadge()
    }
}