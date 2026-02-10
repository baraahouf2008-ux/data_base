package com.example.mytemplate

import MyDatabase
import Product
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
class PlayerActivity : AppCompatActivity() {
    lateinit var myDatabase: MyDatabase
    lateinit var product: Product

    lateinit var prodQuan: EditText
    lateinit var prodId: EditText
    lateinit var prodName: EditText
    lateinit var btnAdd: Button
    lateinit var btnDelete: Button
    lateinit var btnShowList: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        prodQuan = findViewById(R.id.prodQuan)
        prodId = findViewById(R.id.prodId)
        prodName = findViewById(R.id.prodName)
        btnAdd = findViewById(R.id.addBtn)
        btnDelete = findViewById(R.id.delBtn)
        btnShowList = findViewById(R.id.showBtn)

        btnShowList.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            startActivity(intent)
        }

        myDatabase = MyDatabase(this)
    }

    fun addProduct(view: View) {
        val edi = prodId.text.toString().toIntOrNull() ?: 0
        val edn = prodName.text.toString()
        val edq = prodQuan.text.toString().toIntOrNull() ?: 0
        product = Product(edn, edi, edq)
        myDatabase.addProduct(product)
    }

    fun deleteProduct(view: View) {
        val edn = prodName.text.toString()
        product = Product(edn, null, null)
        myDatabase.deleteProduct(product)
    }
}
