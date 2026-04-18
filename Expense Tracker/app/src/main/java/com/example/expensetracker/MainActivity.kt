package com.example.expensetracker

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    // Declare UI elements
    private lateinit var tvBalance: TextView
    private lateinit var tvTotalIncome: TextView
    private lateinit var tvTotalExpense: TextView
    private lateinit var etDescription: EditText
    private lateinit var etAmount: EditText
    private lateinit var rgType: RadioGroup
    private lateinit var btnAddTransaction: Button
    private lateinit var rvTransactions: RecyclerView

    // Transaction list and adapter
    private val transactions = mutableListOf<Transaction>()
    private lateinit var transactionAdapter: TransactionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize UI components
        tvBalance = findViewById(R.id.tvBalance)
        tvTotalIncome = findViewById(R.id.tvTotalIncome)
        tvTotalExpense = findViewById(R.id.tvTotalExpense)
        etDescription = findViewById(R.id.etDescription)
        etAmount = findViewById(R.id.etAmount)
        rgType = findViewById(R.id.rgType)
        btnAddTransaction = findViewById(R.id.btnAddTransaction)
        rvTransactions = findViewById(R.id.rvTransactions)

        // Setup RecyclerView
        transactionAdapter = TransactionAdapter(transactions)
        rvTransactions.layoutManager = LinearLayoutManager(this)
        rvTransactions.adapter = transactionAdapter

        // Add Swipe-to-Delete functionality
        val itemTouchHelperCallback = object : androidx.recyclerview.widget.ItemTouchHelper.SimpleCallback(0, androidx.recyclerview.widget.ItemTouchHelper.LEFT or androidx.recyclerview.widget.ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                transactions.removeAt(position)
                transactionAdapter.notifyItemRemoved(position)
                updateBalance()
                Toast.makeText(this@MainActivity, "Transaction deleted", Toast.LENGTH_SHORT).show()
            }
        }
        androidx.recyclerview.widget.ItemTouchHelper(itemTouchHelperCallback).attachToRecyclerView(rvTransactions)

        // Handle Add Transaction button click
        btnAddTransaction.setOnClickListener {
            addTransaction()
        }
    }

    /**
     * Function to handle adding a new transaction.
     */
    private fun addTransaction() {
        val description = etDescription.text.toString()
        val amountStr = etAmount.text.toString()

        // Basic validation
        if (description.isEmpty() || amountStr.isEmpty()) {
            Toast.makeText(this, "Please enter all details", Toast.LENGTH_SHORT).show()
            return
        }

        val amount = amountStr.toDoubleOrNull()
        if (amount == null) {
            Toast.makeText(this, "Please enter a valid amount", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedTypeId = rgType.checkedRadioButtonId
        val type = if (selectedTypeId == R.id.rbIncome) "Income" else "Expense"

        // Create new transaction and add to list
        val newTransaction = Transaction(transactions.size + 1, description, amount, type)
        transactions.add(0, newTransaction) // Add at the top

        // Notify adapter that data has changed
        transactionAdapter.notifyItemInserted(0)
        rvTransactions.scrollToPosition(0)

        // Reset input fields
        etDescription.text.clear()
        etAmount.text.clear()

        // Update the balance and totals
        updateBalance()
    }

    /**
     * Function to calculate and update the total balance, income, and expense.
     */
    private fun updateBalance() {
        var totalIncome = 0.0
        var totalExpense = 0.0

        for (transaction in transactions) {
            if (transaction.type == "Income") {
                totalIncome += transaction.amount
            } else {
                totalExpense += transaction.amount
            }
        }

        val balance = totalIncome - totalExpense

        // Display updated values
        tvBalance.text = "$ ${String.format("%.2f", balance)}"
        tvTotalIncome.text = "$ ${String.format("%.2f", totalIncome)}"
        tvTotalExpense.text = "$ ${String.format("%.2f", totalExpense)}"
    }
}
