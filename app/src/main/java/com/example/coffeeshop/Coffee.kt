package com.example.coffeeshop
data class Coffee(val id:Int,val name:String,val description:String,val category:String,val basePrice:Int,val emoji:String)
data class CartItem(val coffee:Coffee,val size:String,val quantity:Int,val unitPrice:Int)
