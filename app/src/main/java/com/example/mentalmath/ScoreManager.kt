package com.example.mentalmath



class ScoreManager {



    var score = 0
        private set



    var correctCount = 0
        private set



    fun correct(){


        score += 10

        correctCount++

    }



    fun wrong(){


        correctCount = 0

    }



    fun reset(){


        score = 0

        correctCount = 0

    }


}