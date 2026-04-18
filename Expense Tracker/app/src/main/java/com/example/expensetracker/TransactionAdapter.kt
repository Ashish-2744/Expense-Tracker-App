package com.example.expensetracker

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/**
 * Adapter for the RecyclerView to display transactions.
 */
class TransactionAdapter(private val transactions: List<Transaction>) :
    RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

    /**
     * ViewHolder class to hold the views for each item in the RecyclerView.
     */
    class TransactionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDescription: TextView = view.findViewById(R.id.tvDescription)
        val tvAmount: TextView = view.findViewById(R.id.tvAmount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)
        return TransactionViewHolder(view)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val transaction = transactions[position]
        holder.tvDescription.text = transaction.description
        
        // Use ContextCompat to safely get colors from resources
        val context = holder.itemView.context
        if (transaction.type == "Income") {
            holder.tvAmount.text = "+ $${String.format("%.2f", transaction.amount)}"
            holder.tvAmount.setTextColor(androidx.core.content.ContextCompat.getColor(context, R.color.income_green))
        } else {
            holder.tvAmount.text = "- $${String.format("%.2f", transaction.amount)}"
            holder.tvAmount.setTextColor(androidx.core.content.ContextCompat.getColor(context, R.color.expense_red))
        }
    }

    override fun getItemCount(): Int = transactions.size
}
