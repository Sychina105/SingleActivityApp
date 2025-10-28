package com.example.singleactivityapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_detail, container, false)

        // Получаем переданный элемент
        val item = arguments?.getSerializable("item") as? DataModel

        // Заполняем данные
        view.findViewById<TextView>(R.id.title).text = item?.title
        view.findViewById<TextView>(R.id.description).text = item?.description
        view.findViewById<TextView>(R.id.details).text = item?.details

        return view
    }
}