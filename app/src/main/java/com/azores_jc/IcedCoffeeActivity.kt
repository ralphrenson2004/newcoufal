package com.azores_jc

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class IcedCoffeeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_iced_coffee)

        setAppName()

        // Add+ buttons → go to Orders with item data
        findViewById<TextView>(R.id.btnAdd1).setOnClickListener {
            goToOrders("Iced Americano", 109, R.drawable.p2)
        }
        findViewById<TextView>(R.id.btnAdd2).setOnClickListener {
            goToOrders("Iced Latte", 129, R.drawable.p2)
        }
        findViewById<TextView>(R.id.btnAdd3).setOnClickListener {
            goToOrders("Iced Mocha", 139, R.drawable.p2)
        }
        findViewById<TextView>(R.id.btnAdd4).setOnClickListener {
            goToOrders("Cold Brew", 149, R.drawable.p2)
        }

        // Bottom Navigation
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, Mainpage::class.java)); finish()
        }
        findViewById<LinearLayout>(R.id.navMenu).setOnClickListener {
            startActivity(Intent(this, Mainpage2::class.java)); finish()
        }
        findViewById<LinearLayout>(R.id.navOrders).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.navAccount).setOnClickListener {
            startActivity(Intent(this, AccountActivity::class.java))
        }
    }

    private fun goToOrders(name: String, price: Int, imageRes: Int) {
        val intent = Intent(this, Orders::class.java)
        intent.putExtra("itemName", name)
        intent.putExtra("itemPrice", price)
        intent.putExtra("itemImage", imageRes)
        startActivity(intent)
    }

    private fun setAppName() {
        val appName = findViewById<TextView>(R.id.appName)
        val s = SpannableString("COFF AL.")
        s.setSpan(ForegroundColorSpan(Color.parseColor("#FF9800")), 0, 4, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        s.setSpan(ForegroundColorSpan(Color.parseColor("#FFFFFF")), 4, 8, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        appName.text = s
    }

    override fun onResume() {
        super.onResume()
        setupCartBadge()
    }
}