package com.azores_jc

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class Orders : AppCompatActivity() {

    private var quantity = 1
    private var selectedSugar = "100%"
    private var selectedSize = "M"

    private lateinit var sugar0: LinearLayout
    private lateinit var sugar25: LinearLayout
    private lateinit var sugar50: LinearLayout
    private lateinit var sugar75: LinearLayout
    private lateinit var sugar100: LinearLayout

    private lateinit var sizeS: LinearLayout
    private lateinit var sizeM: LinearLayout
    private lateinit var sizeL: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_orders)

        setAppName()

        // Receive item data
        val itemName  = intent.getStringExtra("itemName") ?: "Item"
        val itemPrice = intent.getIntExtra("itemPrice", 0)
        val itemImage = intent.getIntExtra("itemImage", R.drawable.p1)

        // Show item info on the Orders page
        findViewById<TextView>(R.id.productTitle).text = itemName.uppercase()
        findViewById<ImageView>(R.id.productImage).setImageResource(itemImage)

        val tvQuantity = findViewById<TextView>(R.id.tvQuantity)
        val btnMinus   = findViewById<Button>(R.id.btnMinus)
        val btnPlus    = findViewById<Button>(R.id.btnPlus)
        val fabAddToCart = findViewById<FloatingActionButton>(R.id.fabAddToCart)

        sugar0   = findViewById(R.id.sugar0)
        sugar25  = findViewById(R.id.sugar25)
        sugar50  = findViewById(R.id.sugar50)
        sugar75  = findViewById(R.id.sugar75)
        sugar100 = findViewById(R.id.sugar100)

        sizeS = findViewById(R.id.sizeS)
        sizeM = findViewById(R.id.sizeM)
        sizeL = findViewById(R.id.sizeL)

        // Default selections
        sugar100.isSelected = true
        sizeM.isSelected = true

        // Quantity
        btnMinus.setOnClickListener {
            if (quantity > 1) { quantity--; tvQuantity.text = quantity.toString() }
        }
        btnPlus.setOnClickListener {
            quantity++; tvQuantity.text = quantity.toString()
        }

        // Sugar
        listOf(sugar0 to "0%", sugar25 to "25%", sugar50 to "50%",
            sugar75 to "75%", sugar100 to "100%").forEach { (view, level) ->
            view.setOnClickListener {
                clearSugarSelection(); view.isSelected = true; selectedSugar = level
            }
        }

        // Size
        listOf(sizeS to "S", sizeM to "M", sizeL to "L").forEach { (view, size) ->
            view.setOnClickListener {
                clearSizeSelection(); view.isSelected = true; selectedSize = size
            }
        }

        // FAB → add to CartManager → go to CartActivity
        // In Orders.kt, replace fabAddToCart click listener:
        fabAddToCart.setOnClickListener {
            CartManager.addItem(
                CartItem(
                    name     = itemName,
                    price    = itemPrice,
                    imageRes = itemImage,
                    size     = selectedSize,
                    sugar    = selectedSugar,
                    quantity = quantity
                )
            )
            // Update badge
            setupCartBadge()
            Toast.makeText(this, "$itemName added! Cart: ${CartManager.getTotalCount()} item(s)", Toast.LENGTH_SHORT).show()
        }


        // Bottom nav
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, Mainpage::class.java)); finish()
        }
        findViewById<LinearLayout>(R.id.navMenu).setOnClickListener {
            startActivity(Intent(this, Mainpage2::class.java)); finish()
        }
        // In Orders.kt, change navOrders:
        findViewById<LinearLayout>(R.id.navOrders).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        findViewById<LinearLayout>(R.id.navAccount).setOnClickListener {
            startActivity(Intent(this, AccountActivity::class.java))
        }
    }

    private fun setAppName() {
        val appName = findViewById<TextView>(R.id.appName)
        val spannableString = SpannableString("COFF AL.")
        spannableString.setSpan(ForegroundColorSpan(Color.parseColor("#FF9800")), 0, 4, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannableString.setSpan(ForegroundColorSpan(Color.parseColor("#FFFFFF")), 4, 8, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        appName.text = spannableString
    }

    private fun clearSugarSelection() {
        listOf(sugar0, sugar25, sugar50, sugar75, sugar100).forEach { it.isSelected = false }
    }
    private fun clearSizeSelection() {
        listOf(sizeS, sizeM, sizeL).forEach { it.isSelected = false }
    }
    override fun onResume() {
        super.onResume()
        setupCartBadge()
    }

}