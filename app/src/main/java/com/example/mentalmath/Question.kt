package com.example.mentalmath


data class Question(

    val number1: Float,

    val number2: Float,

    val operation: String

){

    //计算正确答案

    fun getAnswer(): Float {

        return when(operation){

            "+" -> number1 + number2

            "-" -> number1 - number2

            "×" -> number1 * number2

            "÷" -> number1 / number2

            else -> 0f

        }

    }

}