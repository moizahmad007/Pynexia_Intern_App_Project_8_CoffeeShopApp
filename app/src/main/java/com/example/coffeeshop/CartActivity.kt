package com.example.coffeeshop
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
class CartActivity:AppCompatActivity() {
    override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContentView(R.layout.activity_cart);render()}
    private fun render(){
        val lines=CartStore.items.mapIndexed{i,item -> "${i+1}. ${item.coffee.emoji} ${item.coffee.name}\n   Size: ${item.size}   Qty: ${item.quantity}\n   Rs. ${item.unitPrice*item.quantity}"}
        findViewById<TextView>(R.id.cartItems).text=if(lines.isEmpty())"Your cart is empty" else lines.joinToString("\n\n")
        findViewById<TextView>(R.id.cartTotal).text="Total: Rs. ${CartStore.total()}"
        findViewById<Button>(R.id.checkoutButton).setOnClickListener {
            if(CartStore.items.isEmpty()) Toast.makeText(this,"Add coffee to your cart first",Toast.LENGTH_SHORT).show()
            else {CartStore.items.clear();Toast.makeText(this,"Order placed successfully! (Demo)",Toast.LENGTH_LONG).show();finish()}
        }
    }
}
