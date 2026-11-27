package com.example.coffeeshop
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
class MainActivity:AppCompatActivity() {
    private val coffees=listOf(
        Coffee(1,"Cappuccino","Espresso with steamed milk and silky foam","Hot",450,"☕"),
        Coffee(2,"Caramel Latte","Smooth latte with sweet caramel","Hot",520,"🥛"),
        Coffee(3,"Americano","Bold espresso with hot water","Hot",350,"☕"),
        Coffee(4,"Mocha","Espresso blended with chocolate","Hot",500,"🍫"),
        Coffee(5,"Iced Coffee","Chilled coffee served over ice","Cold",420,"🧋"),
        Coffee(6,"Cold Brew","Slow-steeped smooth coffee","Cold",480,"🧊"),
        Coffee(7,"Vanilla Frappe","Blended coffee with vanilla","Cold",550,"🥤"),
        Coffee(8,"Espresso","A concentrated classic coffee shot","Espresso",300,"☕"),
        Coffee(9,"Flat White","Velvety microfoam over espresso","Hot",470,"🥛")
    )
    private lateinit var adapter:CoffeeAdapter
    override fun onCreate(savedInstanceState:Bundle?) {
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_main)
        val recycler=findViewById<RecyclerView>(R.id.productList); recycler.layoutManager=GridLayoutManager(this,2)
        adapter=CoffeeAdapter(coffees){ openDetail(it) }; recycler.adapter=adapter
        val categories=listOf("All","Hot","Cold","Espresso")
        val container=findViewById<LinearLayout>(R.id.categoryContainer)
        categories.forEach { category ->
            val b=Button(this); b.text=category; b.setTextColor(android.graphics.Color.WHITE); b.backgroundTintList=android.content.res.ColorStateList.valueOf(android.graphics.Color.rgb(111,78,55))
            b.setOnClickListener { adapter.update(if(category=="All") coffees else coffees.filter{it.category==category}) }
            container.addView(b)
        }
        findViewById<EditText>(R.id.searchInput).addTextChangedListener(object:TextWatcher {
            override fun beforeTextChanged(s:CharSequence?,start:Int,count:Int,after:Int){}
            override fun onTextChanged(s:CharSequence?,start:Int,before:Int,count:Int){ adapter.update(coffees.filter{it.name.contains(s.toString(),true)||it.category.contains(s.toString(),true)}) }
            override fun afterTextChanged(s:Editable?){}
        })
        findViewById<TextView>(R.id.cartTop).setOnClickListener { startActivity(Intent(this,CartActivity::class.java)) }
    }
    private fun openDetail(coffee:Coffee) { startActivity(Intent(this,DetailActivity::class.java).putExtra("id",coffee.id)) }
    override fun onResume(){super.onResume();findViewById<TextView>(R.id.cartTop)?.text="🛒 ${CartStore.count()}"}
}
