
# 🏦 Bank Management System

A simple **Java-based bank management system** to manage clients, accounts, deposits, and withdrawals.
Supports file-based storage and retrieval of clients and account information. 💾💰

---

## ⚙️ Features

* 👤 Add clients with personal information (Name, CNIC, Contact)
* 💳 Create multiple accounts per client
* 💵 Deposit and withdraw funds from accounts
* 🔎 Search clients and accounts
* 📊 View total bank balance and individual client balance
* 💾 Persist data using Java serialization

---

## 🚀 Getting Started

1. Clone the repository:

```bash
git clone <your-repo-url>
```

2. Open the project in **IntelliJ IDEA** or any Java IDE.

3. Ensure directories for storing data exist:

```text
src/Bank/clients.txt
src/Bank/accounts.txt
src/Bank/persons.txt
```

4. Run the **Driver** class:

```bash
java Bank.Driver
```

5. Follow the console menu to interact with the system:

```
C - Add client
A - Add account
W - Withdraw money
D - Deposit money
I - Client info
B - Bank info
X - Account detail
F - Exit
```

---

## 📝 License

This project is licensed under the **MIT License** – see the [LICENSE](LICENSE) file for details.

---

## 💡 Notes

* Data persistence is handled via Java serialization (`ObjectOutputStream` / `ObjectInputStream`).
* Make sure the `clients.txt`, `accounts.txt`, and `persons.txt` files are writable.
* CNIC is used as the unique identifier for clients.

---

