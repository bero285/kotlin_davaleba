package com.example.kotlin_davaleba_1

open class Account(
    val accountNumber: String,
    val ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("deposit successful, new balance: $$balance")
        } else {
            println("deposit failed")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("withdrawal successful, new balance: \$$balance")
        } else {
            println("withdrawal failed")
        }
    }

    fun printInfo() {
        println("account number: $accountNumber")
        println("owner: $ownerName")
        println("balance: $$balance\n")
    }
}
