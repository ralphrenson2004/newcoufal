package com.azores_jc

data class CartItem(
    val name: String,
    val price: Int,
    val imageRes: Int,
    val size: String,
    val sugar: String,
    var quantity: Int
)

object CartManager {
    val items = mutableListOf<CartItem>()

    fun addItem(item: CartItem) {
        val existing = items.find {
            it.name == item.name && it.size == item.size && it.sugar == item.sugar
        }
        if (existing != null) existing.quantity += item.quantity
        else items.add(item)
    }

    fun removeItem(index: Int) {
        if (index in items.indices) items.removeAt(index)
    }

    fun getTotalCount(): Int = items.sumOf { it.quantity }

    fun getTotalPrice(): Int = items.sumOf { it.price * it.quantity }

    fun clear() = items.clear()
}