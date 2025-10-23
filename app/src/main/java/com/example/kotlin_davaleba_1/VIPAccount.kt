package com.example.kotlin_davaleba_1

class VIPAccount(
    accountNumber: String,
    ownerName: String,
    val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount && amount > 0) {
            super.withdraw(amount + transactionFee)
            println("withdrawal successfull")
        } else {
            println("withdrawal failed")
        }
    }
}
