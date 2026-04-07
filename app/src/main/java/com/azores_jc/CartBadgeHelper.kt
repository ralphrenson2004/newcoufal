package com.azores_jc

import android.content.Intent
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

fun AppCompatActivity.setupCartBadge() {
    val container = findViewById<FrameLayout>(R.id.cartBadgeContainer) ?: return
    val badge = findViewById<TextView>(R.id.cartBadge)

    fun refresh() {
        val count = CartManager.getTotalCount()
        if (count > 0) {
            badge.visibility = View.VISIBLE
            badge.text = if (count > 99) "99+" else count.toString()
        } else {
            badge.visibility = View.GONE
        }
    }

    refresh()

    container.setOnClickListener {
        startActivity(Intent(this, CartActivity::class.java))
    }
}