package com.example.mentalmath


import android.content.Context
import android.media.MediaPlayer
import android.media.SoundPool



class SoundManager(
    private val context: Context
){


    private lateinit var soundPool: SoundPool

    private var clickSound = 0



    fun init(){


        soundPool =
            SoundPool.Builder()
                .setMaxStreams(1)
                .build()



        clickSound =
            soundPool.load(
                context,
                R.raw.sound_effect,
                1
            )

    }




    fun playClick(){


        soundPool.play(

            clickSound,

            1f,

            1f,

            0,

            0,

            1f

        )

    }



    fun playSuccess(){


        MediaPlayer
            .create(
                context,
                R.raw.success
            )
            .start()

    }



    fun playFail(){


        MediaPlayer
            .create(
                context,
                R.raw.fail
            )
            .start()

    }



    fun release(){


        soundPool.release()

    }

}