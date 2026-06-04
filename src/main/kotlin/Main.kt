package ru.netology

val transfer = 104_545
val MINamount = 35

fun main() {
    val amount = (transfer * 0.0075).toInt()
    if (amount < MINamount ) { println ("Вы переводите $transfer рублей, ваша комиссия составила $MINamount рублей") }
        else { println ("Вы переводите $transfer рублей, ваша комиссия составила $amount рублей")
    }
}