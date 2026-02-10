package com.example.mytemplate

import MyDatabase
import Product
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ListView

class MainActivity2 : AppCompatActivity() {
    lateinit var searchedProduct: Product
    lateinit var prodName: EditText
    lateinit var lis: ListView
    lateinit var myDatabase: MyDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        prodName = findViewById(R.id.search)
        lis = findViewById(R.id.Lv)
        myDatabase = MyDatabase(this)
        printData()
    }

    fun find(view: View) {
        val edn = prodName.text.toString()
        searchedProduct = Product(edn, null, null)
        val s = myDatabase.findProduct(searchedProduct)
        lis.adapter = ProductAdapter(this, s)
    }

    fun printData() {
        val dbString = myDatabase.ToString()
        lis.adapter = ProductAdapter(this, dbString)
    }
}
