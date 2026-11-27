package com.example.coffeeshop
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
class CoffeeAdapter(private var items:List<Coffee>,private val onView:(Coffee)->Unit):RecyclerView.Adapter<CoffeeAdapter.Holder>() {
    class Holder(v:View):RecyclerView.ViewHolder(v) {
        val emoji:TextView=v.findViewById(R.id.coffeeEmoji); val name:TextView=v.findViewById(R.id.coffeeName)
        val desc:TextView=v.findViewById(R.id.coffeeDescription); val price:TextView=v.findViewById(R.id.coffeePrice)
        val button:Button=v.findViewById(R.id.viewButton)
    }
    override fun onCreateViewHolder(parent:ViewGroup,viewType:Int)=Holder(LayoutInflater.from(parent.context).inflate(R.layout.item_coffee,parent,false))
    override fun getItemCount()=items.size
    override fun onBindViewHolder(h:Holder,position:Int) {
        val coffee=items[position]; h.emoji.text=coffee.emoji; h.name.text=coffee.name
        h.desc.text=coffee.description; h.price.text="From Rs. ${coffee.basePrice}"
        h.button.setOnClickListener { onView(coffee) }; h.itemView.setOnClickListener { onView(coffee) }
    }
    fun update(newItems:List<Coffee>) { items=newItems; notifyDataSetChanged() }
}
