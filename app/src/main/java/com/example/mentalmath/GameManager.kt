package com.example.mentalmath


import kotlin.math.abs
import kotlin.random.Random



class GameManager {


    //当前题目

    var currentQuestion: Question? = null



    //生成题目

    fun generateQuestion(): Question {


        val number1 =
            Random.nextInt(1,99).toFloat()


        val number2 =
            Random.nextInt(1,99).toFloat()


        val operators =
            arrayOf("+","-","×","÷")


        val operation =
            operators.random()



        //防止除0

        val safeNumber2 =
            if(operation=="÷" && number2==0f)
                1f
            else
                number2



        currentQuestion =
            Question(
                number1,
                safeNumber2,
                operation
            )


        return currentQuestion!!

    }



    //检查答案

    fun checkAnswer(userAnswer:Float):Boolean{


        val question =
            currentQuestion ?: return false



        val correct =
            question.getAnswer()



        return if(question.operation=="÷"){

            abs(correct-userAnswer)<0.001

        }else{

            correct==userAnswer

        }

    }


}