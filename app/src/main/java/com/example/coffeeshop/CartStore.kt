package com.example.coffeeshop
object CartStore {
    val items = mutableListOf<CartItem>()
    fun add(item:CartItem) { items.add(item) }
    fun total():Int = items.sumOf { it.unitPrice * it.quantity }
    fun count():Int = items.sumOf { it.quantity }
}
