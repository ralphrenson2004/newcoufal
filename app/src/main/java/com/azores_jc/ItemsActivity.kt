package com.azores_jc

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ItemsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_items)

        // Back button


        // Add button listeners
        // In ItemsActivity.kt — replace all btnAdd listeners:
        fun goToOrders(name: String, price: Int, imageRes: Int) {
            val intent = Intent(this, Orders::class.java)
            intent.putExtra("itemName", name)
            intent.putExtra("itemPrice", price)
            intent.putExtra("itemImage", imageRes)
            startActivity(intent)
        }

        findViewById<TextView>(R.id.btnAdd1).setOnClickListener {
            goToOrders("Espresso", 89, R.drawable.p1)
        }
        findViewById<TextView>(R.id.btnAdd2).setOnClickListener {
            goToOrders("Americano", 99, R.drawable.p1)
        }
        findViewById<TextView>(R.id.btnAdd3).setOnClickListener {
            goToOrders("Cappuccino", 119, R.drawable.p1)
        }
        findViewById<TextView>(R.id.btnAdd4).setOnClickListener {
            goToOrders("Latte", 129, R.drawable.p1)
        }

        // Bottom Navigation
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, Mainpage::class.java)); finish() }
        findViewById<LinearLayout>(R.id.navMenu).setOnClickListener {
            startActivity(Intent(this, Mainpage2::class.java)); finish() }
        // Change navOrders to go to CartActivity
        findViewById<LinearLayout>(R.id.navOrders).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.navAccount).setOnClickListener {
            startActivity(Intent(this, AccountActivity::class.java)) }
    }
    override fun onResume() {
        super.onResume()
        setupCartBadge()
    }
}