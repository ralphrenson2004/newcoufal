package com.azores_jc

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_cart)
        setAppName()
        renderCartItems()

        findViewById<Button>(R.id.btnPlaceOrder).setOnClickListener {
            if (CartManager.items.isEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            // Confirmation dialog
            AlertDialog.Builder(this)
                .setTitle("Confirm Order")
                .setMessage("Place order for ${CartManager.getTotalCount()} item(s)?\nTotal: ₱${CartManager.getTotalPrice()}")
                .setPositiveButton("Yes, Order!") { _, _ ->
                    CartManager.clear()
                    Toast.makeText(this, "Order placed! Thank you ☕", Toast.LENGTH_LONG).show()
                    startActivity(Intent(this, Mainpage::class.java))
                    finish()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, Mainpage::class.java)); finish()
        }
        findViewById<LinearLayout>(R.id.navMenu).setOnClickListener {
            startActivity(Intent(this, Mainpage2::class.java)); finish()
        }
        findViewById<LinearLayout>(R.id.navOrders).setOnClickListener { }
        findViewById<LinearLayout>(R.id.navAccount).setOnClickListener {
            startActivity(Intent(this, AccountActivity::class.java))
        }
    }

    private fun renderCartItems() {
        val container = findViewById<LinearLayout>(R.id.cartItemsContainer)
        val tvTotal   = findViewById<TextView>(R.id.tvTotal)
        container.removeAllViews()

        if (CartManager.items.isEmpty()) {
            val empty = TextView(this)
            empty.text = "Your cart is empty"
            empty.gravity = Gravity.CENTER
            empty.textSize = 16f
            empty.setTextColor(Color.GRAY)
            empty.setPadding(0, 48.dp, 0, 0)
            container.addView(empty)
            tvTotal.text = "Total: ₱0"
            return
        }

        CartManager.items.forEachIndexed { index, item ->
            val card = CardView(this).apply {
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).also { it.bottomMargin = 12.dp }
                radius = 16f.dp
                cardElevation = 4f.dp
                setCardBackgroundColor(Color.WHITE)
            }

            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(12.dp, 12.dp, 12.dp, 12.dp)
            }

            // Image
            val img = ImageView(this).apply {
                layoutParams = LinearLayout.LayoutParams(80.dp, 80.dp)
                setImageResource(item.imageRes)
                scaleType = ImageView.ScaleType.CENTER_CROP
                setBackgroundResource(R.drawable.rounded_image)
            }

            // Info
            val info = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
                    .also { it.marginStart = 12.dp }
            }

            info.addView(TextView(this).apply {
                text = item.name
                textSize = 15f
                setTypeface(null, Typeface.BOLD)
                setTextColor(Color.BLACK)
            })
            info.addView(TextView(this).apply {
                text = "Size: ${item.size}  •  Sugar: ${item.sugar}"
                textSize = 11f
                setTextColor(Color.GRAY)
            })
            info.addView(TextView(this).apply {
                text = "₱${item.price}"
                textSize = 14f
                setTypeface(null, Typeface.BOLD)
                setTextColor(Color.parseColor("#FF9800"))
                setPadding(0, 2.dp, 0, 0)
            })

            // Qty row
            val qtyRow = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).also { it.topMargin = 6.dp }
            }

            val tvQty = TextView(this).apply {
                text = item.quantity.toString()
                textSize = 15f
                setTypeface(null, Typeface.BOLD)
                setTextColor(Color.BLACK)
                gravity = Gravity.CENTER
                layoutParams = LinearLayout.LayoutParams(36.dp, LinearLayout.LayoutParams.WRAP_CONTENT)
            }

            val btnMinus = makeQtyButton("−") {
                if (item.quantity > 1) {
                    item.quantity--
                    tvQty.text = item.quantity.toString()
                    updateTotal(tvTotal)
                } else {
                    CartManager.removeItem(index)
                    renderCartItems()
                }
            }

            val btnPlus = makeQtyButton("+") {
                item.quantity++
                tvQty.text = item.quantity.toString()
                updateTotal(tvTotal)
            }

            qtyRow.addView(btnMinus)
            qtyRow.addView(tvQty)
            qtyRow.addView(btnPlus)
            info.addView(qtyRow)

            row.addView(img)
            row.addView(info)
            card.addView(row)
            container.addView(card)
        }

        updateTotal(tvTotal)
    }

    private fun makeQtyButton(label: String, onClick: () -> Unit): TextView {
        return TextView(this).apply {
            text = label
            textSize = 16f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.parseColor("#FF9800"))
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(32.dp, 32.dp)
            setPadding(0, 0, 0, 0)
            setOnClickListener { onClick() }
        }
    }

    private fun updateTotal(tvTotal: TextView) {
        tvTotal.text = "Total: ₱${CartManager.getTotalPrice()}"
    }

    private fun setAppName() {
        val appName = findViewById<TextView>(R.id.appName)
        val s = SpannableString("COFF AL.")
        s.setSpan(ForegroundColorSpan(Color.parseColor("#FF9800")), 0, 4, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        s.setSpan(ForegroundColorSpan(Color.parseColor("#FFFFFF")), 4, 8, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        appName.text = s
    }

    // Extension helpers
    private val Int.dp get() = (this * resources.displayMetrics.density).toInt()
    private val Float.dp get() = this * resources.displayMetrics.density

    override fun onResume() {
        super.onResume()
        setupCartBadge()
    }
}