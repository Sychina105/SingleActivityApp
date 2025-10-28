package com.example.singleactivityapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ListFragment())
                .commit()
        }
    }

    fun showDetails(item: DataModel) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, DetailFragment().apply {
                arguments = Bundle().apply {
                    putSerializable("item", item)
                }
            })
            .addToBackStack("detail")
            .commit()
    }
}