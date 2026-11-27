package com.example.coffeeshop
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
class DetailActivity:AppCompatActivity() {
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
    private var quantity=1
    private lateinit var coffee:Coffee
    private var size="Small"
    private var unitPrice=0
    override fun onCreate(savedInstanceState:Bundle?) {
        super.onCreate(savedInstanceState);setContentView(R.layout.activity_detail)
        coffee=coffees.first{it.id==intent.getIntExtra("id",1)}
        findViewById<TextView>(R.id.detailEmoji).text=coffee.emoji
        findViewById<TextView>(R.id.detailName).text=coffee.name
        findViewById<TextView>(R.id.detailDescription).text=coffee.description
        val group=findViewById<RadioGroup>(R.id.sizeGroup)
        group.setOnCheckedChangeListener { _,checked ->
            size=when(checked){R.id.mediumSize->"Medium";R.id.largeSize->"Large";else->"Small"}
            updatePrice()
        }
        findViewById<Button>(R.id.minusButton).setOnClickListener{if(quantity>1)quantity--;updateQuantity()}
        findViewById<Button>(R.id.plusButton).setOnClickListener{quantity++;updateQuantity()}
        findViewById<Button>(R.id.addToCartButton).setOnClickListener {
            CartStore.add(CartItem(coffee,size,quantity,unitPrice))
            Toast.makeText(this,"Added to cart",Toast.LENGTH_SHORT).show();finish()
        }
        updatePrice()
    }
    private fun updateQuantity(){findViewById<TextView>(R.id.quantityText).text=quantity.toString();updatePrice()}
    private fun updatePrice(){
        val extra=when(size){"Medium"->100;"Large"->180;else->0}
        unitPrice=coffee.basePrice+extra
        findViewById<TextView>(R.id.detailPrice).text="Rs. ${unitPrice*quantity}"
    }
}
