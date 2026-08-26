package com.example.endangeredanimals

import android.app.Activity
import android.content.Intent
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView

class AnimalAdapter(val activity : Activity, val animals :List<Animal>) : RecyclerView.Adapter<AnimalAdapter.AnimalVH>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AnimalVH {
        return AnimalVH(activity.layoutInflater.inflate(R.layout.animal_list_item,parent,false))
    }

    override fun onBindViewHolder(
        holder: AnimalVH,
        position: Int
    ) {
        holder.apply {
            name.text = activity.getString(animals[position].name)
            image.setImageResource(animals[position].image)

            if (animals[position].bg == Constants.SEA_BG){
                bg.setImageResource(R.drawable.sea)
            }
            else
                bg.setImageResource(R.drawable.forest)

        }
        holder.container.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,animals[position].webSite.toUri())
            activity.startActivity(intent)
        }
    }

    override fun getItemCount() = animals.size

    class AnimalVH(view : View) : RecyclerView.ViewHolder(view) {
        val container : CardView = view.findViewById(R.id.container_cv)
        val image : ImageView= view.findViewById(R.id.animal_IV)
        val name : TextView = view.findViewById(R.id.animal_TV)
        val bg : ImageView = view.findViewById(R.id.bg_iv)

    }
}