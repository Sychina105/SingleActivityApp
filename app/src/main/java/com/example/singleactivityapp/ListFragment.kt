package com.example.singleactivityapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListFragment : Fragment() {

    private val items = listOf(
        DataModel(
            1,
            "1",
            "1",
            "1."
        ),
        DataModel(
            2,
            "2",
            "2",
            "2"
        ),
        DataModel(
            3,
            "пк в тыщ 50 выйдет",
            "икс за 20 толкану ",
            "остальное и надо тыщ 30 еще."
        ),
        DataModel(
            4,
            "автф",
            "нгту",
            "дилдо в жопе хуй во рту."
        ),
        DataModel(
            5,
            "надо еще диплом делать",
            "бляя",
            "ебаться охота"
        )
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_list, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recycler_view)

        recyclerView.layoutManager = LinearLayoutManager(activity)
        recyclerView.adapter = ItemAdapter(items) { item ->
            (activity as MainActivity).showDetails(item)
        }

        return view
    }
}