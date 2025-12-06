# 🤝 Contributing to OOPSiess!! Club Bank System

We welcome contributions from all club members! This project is designed to be a learning exercise in Java and Object-Oriented Programming (OOP).

Please follow these guidelines to ensure smooth collaboration and maintain code quality.

## 🚀 How to Contribute

1.  **Clone the Repository:** Start by cloning the project to your local machine.
2.  **Create a New Branch:** Before making any changes, create a new branch for your feature or fix. Use a descriptive name (e.g., `feature/overdraft-current-account` or `fix/input-validation`).
    ```bash
    git checkout -b feature/your-branch-name
    ```
3.  **Code and Test:** Implement your feature or fix, ensuring your code adheres to the style guide below and that the application runs without errors.
4.  **Commit:** Commit your changes with a clear, descriptive message (see Style Guide).
5.  **Push:** Push your branch to GitHub.
    ```bash
    git push origin feature/your-branch-name
    ```
6.  **Submit a Pull Request (PR):** Go to the GitHub repository page and open a Pull Request from your branch to the `master` branch. Explain what you did and why.

## 💡 Areas for Contribution (Features to Work On)

We have several features planned to extend the system's functionality and robustness. Please pick one item below, discuss it with the project lead (if necessary), and create a dedicated branch for it.

### 1. New Account Type Implementation (High Priority)

| Feature | Description | File(s) to Modify | OOP Concept |
| :--- | :--- | :--- | :--- |
| **Current Account** | Implement a new class for Current/Checking accounts that allows withdrawals to exceed the balance up to a defined **`overdraftLimit`**. | `CurrentAccount.java` (New File), `Bank.java` (Update `createAccount`, `withdraw`) | Inheritance, Polymorphism |

### 2. Robustness and Error Handling

| Feature | Description | File(s) to Modify | Goal |
| :--- | :--- | :--- | :--- |
| **Input Validation** | Improve `MainApp.java` to ensure the user inputs are always positive numbers where amounts are expected, preventing crashes due to bad input. | `MainApp.java` | Robustness |
| **Handle Non-Numeric Input** | Prevent `Scanner` crashes when the user enters text instead of a number in the menu. | `MainApp.java` | Robustness |

### 3. Reporting and Data Management

| Feature | Description | File(s) to Modify | Goal |
| :--- | :--- | :--- | :--- |
| **Transaction History** | Add a method to display a list of all deposits and withdrawals for a specific account. Requires adding a `List<String>` attribute to the `Account` class. | `Account.java`, `Bank.java`, `MainApp.java` | Feature Extension |
| **List All Accounts** | Add a menu option to print a list of all accounts currently stored in the `Bank` manager. | `Bank.java`, `MainApp.java` | Feature Extension |

---

## 📝 Coding Style Guide

To keep the project clean, please adhere to the following standards:

* **Indentation:** Use 4 spaces for indentation.
* **Naming Conventions:** Follow standard Java naming conventions:
    * Classes use **PascalCase** (e.g., `SavingsAccount`).
    * Variables and methods use **camelCase** (e.g., `accountNumber`, `depositFunds`).
    * Constants (if any) use **UPPER_SNAKE_CASE**.
* **Commit Messages:** Use concise and clear commit prefixes:
    * `feat:` for new features (e.g., `feat: Implemented CurrentAccount class.`)
    * `fix:` for bug fixes (e.g., `fix: Resolved Scanner crash issue.`)
    * `docs:` for documentation updates (e.g., `docs: Updated README.md.`)
    * `refactor:` for code restructuring without changing functionality.

Thank you for helping to build the OOPSiess!! Club Bank System!