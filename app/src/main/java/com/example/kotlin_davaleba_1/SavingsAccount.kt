package com.example.kotlin_davaleba_1

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {
    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("withdrawal limit exceded")
            return
        }
        super.withdraw(amount)
    }
}