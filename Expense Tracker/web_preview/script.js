const balance = document.getElementById('balance');
const totalIncome = document.getElementById('total-income');
const totalExpense = document.getElementById('total-expense');
const list = document.getElementById('list');
const description = document.getElementById('description');
const amount = document.getElementById('amount');
const addBtn = document.getElementById('add-btn');

let transactions = [];

function addTransaction() {
    const desc = description.value;
    const amt = parseFloat(amount.value);
    const type = document.querySelector('input[name="type"]:checked').value;

    if (desc.trim() === '' || isNaN(amt)) {
        alert('Please enter valid data');
        return;
    }

    const transaction = {
        id: Math.floor(Math.random() * 1000000),
        description: desc,
        amount: amt,
        type: type
    };

    transactions.push(transaction);
    updateUI();
    
    description.value = '';
    amount.value = '';
}

function updateUI() {
    list.innerHTML = '';
    
    let totalInc = 0;
    let totalExp = 0;

    transactions.forEach(transaction => {
        const item = document.createElement('li');
        item.classList.add(transaction.type.toLowerCase());
        
        const sign = transaction.type === 'Income' ? '+' : '-';
        
        item.innerHTML = `
            ${transaction.description} 
            <span>${sign}$ ${transaction.amount.toFixed(2)}</span>
            <button class="delete-btn" onclick="removeTransaction(${transaction.id})">x</button>
        `;
        
        list.appendChild(item);

        if (transaction.type === 'Income') {
            totalInc += transaction.amount;
        } else {
            totalExp += transaction.amount;
        }
    });

    const bal = totalInc - totalExp;

    balance.innerText = `$ ${bal.toFixed(2)}`;
    totalIncome.innerText = `$ ${totalInc.toFixed(2)}`;
    totalExpense.innerText = `$ ${totalExp.toFixed(2)}`;
}

function removeTransaction(id) {
    transactions = transactions.filter(t => t.id !== id);
    updateUI();
}

addBtn.addEventListener('click', addTransaction);
