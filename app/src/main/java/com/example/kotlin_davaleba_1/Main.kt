package com.example.kotlin_davaleba_1

fun main() {
    val savings = SavingsAccount("S101", "Giorgi G.")
    val vip = VIPAccount("V202", "Mariam A.")

    savings.deposit(1000.0)
    vip.deposit(1000.0)

    savings.withdraw(600.0)
    savings.withdraw(400.0)

    vip.withdraw(500.0)

    savings.printInfo()
    vip.printInfo()
}
