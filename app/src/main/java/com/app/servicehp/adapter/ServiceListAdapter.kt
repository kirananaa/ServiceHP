package com.app.servicehp.v1.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.app.servicehp.v1.databinding.ItemServiceRowBinding
import com.app.servicehp.v1.model.ServiceItem
import java.text.NumberFormat
import java.util.Locale

class ServiceListAdapter(
    context: Context,
    private val items: List<ServiceItem>
) : ArrayAdapter<ServiceItem>(context, 0, items) {

    private val rupiah = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val binding: ItemServiceRowBinding
        val view: View

        if (convertView == null) {
            binding = ItemServiceRowBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
            view = binding.root
            view.tag = binding
        } else {
            view = convertView
            binding = view.tag as ItemServiceRowBinding
        }

        val item = items[position]

        binding.imgService.setImageResource(item.imageResId)
        binding.tvName.text = item.name
        binding.tvServiceCenter.text = item.serviceCenter
        binding.tvPrice.text = rupiah.format(item.price)
        binding.tvRating.text = "⭐ ${item.rating}"

        return view
    }
}