# 🏦 Digital Banking System

**A Java 21 command-line banking simulator with account management, transfers, and local JSON storage.**

Java 21 · Maven · Jackson · JUnit 5

## What you can do

| Menu option | Action |
| --- | --- |
| **1. Create an Account** | Open an account with a numeric ID, an owner name, and a starting balance. |
| **2. Deposit** | Add funds to an existing account. |
| **3. Withdraw** | Remove funds when the account has enough balance. |
| **4. Check Balance** | Look up an account by ID and view its current balance. |
| **5. Transfer** | Move funds between two accounts. |
| **6. Exit** | Save the current state and close the app. |

The app uses `BigDecimal` for monetary amounts and records timestamped transactions in each affected account’s history.

## Quick start

Install **JDK 21** and **Apache Maven**. From the project root, run:

```sh
mvn compile exec:java "-Dexec.mainClass=org.example.Main"
```

In IntelliJ IDEA, open `pom.xml` as a Maven project, select JDK 21, and run `Main.main()`. Set the run configuration’s working directory to the project root.

## Try a transfer

1. Create account **101** for **Alex** with a starting balance of **100.00**.
2. Create account **102** for **Sam** with a starting balance of **25.00**.
3. Choose **Transfer** and send **20.00** from **101** to **102**.
4. Choose **Check Balance**. Alex should have **80.00** and Sam should have **45.00**.
5. Choose **Exit** to save, then relaunch to see the saved balances.

## How it works

| Class | Responsibility |
| --- | --- |
| `Main` | Runs the menu and reads terminal input. |
| `BankAccountManager` | Manages accounts and processes deposits, withdrawals, and transfers. |
| `BankAccount` and `Transaction` | Represent balances and transaction history. |
| `BankData` and `SaveLoad` | Read and write account data with Jackson. |

The app loads `bank-data.json` from its working directory at startup and writes it when you select **Exit**. The file stores account names, balances, and transaction history. Keep it local when publishing the project.

## Run the tests

```sh
mvn test
```

The JUnit 5 suite lives in [BankAccountManagerTest.java](src/test/java/org/example/BankAccountManagerTest.java).
