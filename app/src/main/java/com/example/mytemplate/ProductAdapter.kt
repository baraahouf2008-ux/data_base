package com.example.mytemplate

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.TextView

class ProductAdapter(context: Context, private val objects: Array<Array< String>>) :
    ArrayAdapter<Array<String>>(context, R.layout.item, objects) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val l=LayoutInflater.from(context)
        val view=l.inflate(R.layout.item,parent,false)

        view.findViewById<TextView>(R.id.pId).text=objects[position][0]
        view.findViewById<TextView>(R.id.pName).text=objects[position][1]
        view.findViewById<TextView>(R.id.pQuantity).text=objects[position][2]
        return view

    }
}