package com.example.mentalmath



import android.widget.ImageButton
import android.widget.TextView
import android.widget.Button



class ButtonManager(


    private val input:TextView,


    private val operationButton:Button,


    private val soundManager:SoundManager


){



    fun init(){


        //数字按钮以后传入


    }





    fun addNumber(number:String){


        input.text =
            input.text.toString()+number


        soundManager.playClick()

    }




    fun delete(){


        val text =
            input.text.toString()



        if(text.isNotEmpty()){


            input.text =
                text.substring(
                    0,
                    text.length-1
                )

        }


    }





    fun getInput():Float{


        return input.text
            .toString()
            .toFloat()


    }



    fun getOperation():String{


        return operationButton.text.toString()

    }


}