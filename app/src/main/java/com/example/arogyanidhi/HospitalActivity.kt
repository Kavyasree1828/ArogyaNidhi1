package com.example.arogyanidhi

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class HospitalActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_hospital)

        val listView = findViewById<ListView>(R.id.listHospital)

        val hospitals = arrayOf(
            "Kolar Government Hospital",
            "Bangalore Medical Hospital",
            "Apollo Hospital",
            "District Health Center"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            hospitals
        )

        listView.adapter = adapter
    }
}