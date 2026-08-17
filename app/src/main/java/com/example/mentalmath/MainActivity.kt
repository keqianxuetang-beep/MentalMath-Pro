package com.example.mentalmath
import android.annotation.SuppressLint
import android.graphics.drawable.AnimationDrawable
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.SoundPool
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.abs
import kotlin.math.pow
import kotlin.random.Random
import com.airbnb.lottie.LottieAnimationView
class MainActivity : AppCompatActivity() {
    //=========================
    // 声音
    //=========================
    private lateinit var soundPool: SoundPool
    private var clickSound = 0
    private var failSound = 0
    private var successSound = 0
    //=========================
    // 控件
    //=========================
    private lateinit var titleIcon: ImageView
    private lateinit var tvInput: TextView
    private lateinit var button0: ImageButton
    private lateinit var button1: ImageButton
    private lateinit var button2: ImageButton
    private lateinit var button3: ImageButton
    private lateinit var button4: ImageButton
    private lateinit var button5: ImageButton
    private lateinit var button6: ImageButton
    private lateinit var button7: ImageButton
    private lateinit var button8: ImageButton
    private lateinit var button9: ImageButton
    private lateinit var deleteButton: ImageButton
    private lateinit var backSpaceButton: ImageButton
    private lateinit var enterButton: ImageButton
    private lateinit var minusButton: ImageButton
    private lateinit var pointButton: ImageButton
    private lateinit var eye_left_Button: ImageButton
    private lateinit var leftText: TextView
    private lateinit var rightText: TextView
    private lateinit var title: TextView
    private lateinit var numberofaddition: TextView
    private lateinit var numberofsubtraction: TextView
    private lateinit var numberofmultiplication: TextView
    private lateinit var numberofdivision: TextView
    private lateinit var operationButton: Button
    private lateinit var Addition: Button
    private lateinit var subtraction: Button
    private lateinit var multiplication: Button
    private lateinit var division: Button
    private var numberOfDigits: Int = 1
    private var flagOperation: String = ""
    private var countAddition:Int=1
    private var countSubtraction:Int=1
    private var countMultiplication:Int=1
    private var countDivision:Int=1
    private lateinit var fireworkView: LottieAnimationView
    //=========================
    // 生命周期
    //=========================
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        initSound()
        initView()
        initButton()
        generateNumbers()
        // 标题动画
        val animation1 = AnimationUtils.loadAnimation(this, R.anim.title_bar_animation)
        title.startAnimation(animation1)
        // 眼睛动画
        eye_left_Button.setImageResource(R.drawable.eye_blink)
        val animation2 = eye_left_Button.drawable as AnimationDrawable
        animation2.start()
    }
    //=========================
    // 判断答案
    //=========================
    private fun checkAnswer(){
        val input =
            tvInput.text.toString()
        // 输入合法性检查
        if(isInputInvalid(input)){
            playFailSound()
            return
        }
        val userAnswer = input.toFloatOrNull()
        if(userAnswer == null){
            playFailSound()
            return
        }
        val number1 = leftText.text.toString().toFloat()
        val number2 = rightText.text.toString().toFloat()
        val correctAnswer =
            when(operationButton.text.toString()){
                "+" ->{
                    flagOperation="addition"
                    number1 + number2
                }
                "-" ->{
                    flagOperation="subtraction"
                    number1 - number2
                }
                "×" ->{
                    flagOperation="multiplication"
                    number1 * number2
                }
                "÷" ->{
                    flagOperation="division"
                    number1 / number2
                }
                else ->
                    0f
            }
        if(abs((correctAnswer - userAnswer) )< 0.001){
            playSuccessSound()
            //烟花
            fireworkView.setAnimation(R.raw.fireworks)
            fireworkView.playAnimation()
            if (flagOperation=="addition"){
                numberofaddition.text="addition\n\n"+countAddition++.toString()
            }
            if (flagOperation=="subtraction"){
                numberofsubtraction.text="subtraction\n\n"+countSubtraction++.toString()
            }
            if (flagOperation=="multiplication"){
                numberofmultiplication.text="multiplication\n\n"+countMultiplication++.toString()
            }
            if (flagOperation=="division"){
                numberofdivision.text="division\n\n"+countDivision++.toString()
            }
            generateNumbers()
            tvInput.text = ""
        }else{
            playFailSound()
        }
    }
    //=========================
    // 输入错误检查
    //=========================
    private fun isInputInvalid(text:String):Boolean{
        return text.count{it=='.'}>1
                ||
                text.startsWith(".")
                ||
                text.startsWith("-.")
                ||
                text=="-"
    }
    //=========================
    // 初始化声音
    //=========================
    private fun initSound(){
        soundPool = SoundPool
            .Builder()
            .setMaxStreams(1)
            .setAudioAttributes(AudioAttributes.Builder()
                                .setUsage(AudioAttributes.USAGE_GAME)
                                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                                .build()
                                )
            .build()
        clickSound = soundPool.load(
                this,
                R.raw.sound_effect,
                1
            )
        failSound = soundPool.load(
            this,
            R.raw.fail,
            1
        )
        successSound = soundPool.load(
            this,
            R.raw.success,
            1
        )
    }
    //=========================
    // 获取控件
    //=========================
    private fun initView(){
        titleIcon = findViewById(R.id.titleIcon)
        tvInput = findViewById(R.id.tvInput)
        button0 = findViewById(R.id.button0)
        button1 = findViewById(R.id.button1)
        button2 = findViewById(R.id.button2)
        button3 = findViewById(R.id.button3)
        button4 = findViewById(R.id.button4)
        button5 = findViewById(R.id.button5)
        button6 = findViewById(R.id.button6)
        button7 = findViewById(R.id.button7)
        button8 = findViewById(R.id.button8)
        button9 = findViewById(R.id.button9)
        eye_left_Button=findViewById(R.id.eye_left_Button)
        deleteButton = findViewById(R.id.deleteButton)
        backSpaceButton = findViewById(R.id.backSpaceButton)
        enterButton = findViewById(R.id.enterButton)
        minusButton = findViewById(R.id.minus_sign_button)
        pointButton = findViewById(R.id.number_point_button)
        operationButton = findViewById(R.id.operationButton)
        leftText = findViewById(R.id.leftText)
        rightText = findViewById(R.id.rightText)
        title = findViewById(R.id.title)
        Addition = findViewById(R.id.Addition)
        subtraction = findViewById(R.id.subtraction)
        multiplication = findViewById(R.id.multiplication)
        division = findViewById(R.id.division)
        fireworkView = findViewById(R.id.fireworkView)
        numberofaddition = findViewById(R.id.numberofaddition)
        numberofsubtraction = findViewById(R.id.numberofsubtraction)
        numberofmultiplication = findViewById(R.id.numberofmultiplication)
        numberofdivision = findViewById(R.id.numberofdivision)
    }
    //=========================
    // 初始化按钮及各点击事件
    //=========================
    private fun initButton(){
        // 添加按钮动画
        val imageButtons =
            arrayOf(
                button0,
                button1,
                button2,
                button3,
                button4,
                button5,
                button6,
                button7,
                button8,
                button9,
                deleteButton,
                enterButton,
                minusButton,
                pointButton
            )
        imageButtons.forEach {
            addButtonAnimation(it)
        }
        // 数字按钮
        initNumberButtons()
        // 减号
        minusButton.setOnClickListener {
            tvInput.append("-")
            playClickSound()
        }
        // 小数点
        pointButton.setOnClickListener {
            tvInput.append(".")
            playClickSound()
        }
        // 删除
        deleteButton.setOnClickListener {
            tvInput.text = ""
            playClickSound()
        }
        // 退格
        backSpaceButton.setOnClickListener {
            val text = tvInput.text.toString()
            if(text.isNotEmpty()){
                tvInput.text = text.substring(
                    0,
                    text.length-1
                )
            }
            playClickSound()
        }
        // 确认
        enterButton.setOnClickListener {
            //若式子完整，计算之，当计算器用
            val result = calculateExpression(tvInput)
            val resultText  = String.format("%.5f", result)
            if (result != null) {
                tvInput.text = resultText.toString()
            }
            else{
                //若不完整，只是一数字，则检查之，当口算检查功能用
                checkAnswer()
            }
        }
        // 运算符切换
        val operators =
            arrayOf(
                "-",
                "×",
                "÷",
                "+"
            )
        var index = 0
        operationButton.setOnClickListener {
            operationButton.text =
                operators[index]
            when (index) {
                0 -> {
                    // index = 0 时执行
                    flagOperation="addition"
                }
                1 -> {
                    // index = 1 时执行
                    flagOperation="subtraction"
                }
                2 -> {
                    // index = 2 时执行
                    flagOperation="multiplication"
                }
                3 -> {
                    // index = 3 时执行
                    flagOperation="division"
                }
                else -> {
                    // 其他值
                    println("其他情况")
                }
            }
            index++
            if(index == operators.size){
                index = 0
            }
            playClickSound()
        }
        Addition.setOnClickListener {
            flagOperation="addition"
            //-----是否满足输入运算符的条件--start-----
            val text = tvInput.text.toString()
            // 判断TextView中是否已经有数字
            if (text.any { it.isDigit() }) {
                // 若满足有数字的要求，就添加运算符，当计算器使用
                tvInput.text = text + "+"
                playClickSound()
            }
            else{
                //若不满足，则当口算检查功能使用
                operationButton.text ="+"
                playClickSound()
            }
            //-----是否满足输入运算符的条件--end-----
        }
        subtraction.setOnClickListener {
            flagOperation="subtraction"
            //-----是否满足输入运算符的条件--start-----
            val text = tvInput.text.toString()
            // 判断TextView中是否已经有数字
            if (text.any { it.isDigit() }) {
                // 若满足有数字的要求，就添加运算符，当计算器使用
                tvInput.text = text + "-"
                playClickSound()
            }
            else{
                //若不满足，则当口算检查功能使用
                operationButton.text = "-"
                playClickSound()
            }
            //-----是否满足输入运算符的条件--end-----
        }
        multiplication.setOnClickListener {
            flagOperation="multiplication"
            val text = tvInput.text.toString()
            // 判断TextView中是否已经有数字
            if (text.any { it.isDigit() }) {
                // 若满足有数字的要求，就添加运算符，当计算器使用
                tvInput.text = text + "×"
                playClickSound()
            }
            else{
                //若不满足，则当口算检查功能使用
                operationButton.text = "×"
                playClickSound()
            }
            //-----是否满足输入运算符的条件--end-----
        }
        division.setOnClickListener {
            flagOperation="division"
            val text = tvInput.text.toString()
            // 判断TextView中是否已经有数字
            if (text.any { it.isDigit() }) {
                // 若满足有数字的要求，就添加运算符，当计算器使用
                tvInput.text = text + "÷"
                playClickSound()
            }
            else{
                //若不满足，则当口算检查功能使用
                operationButton.text = "÷"
                playClickSound()
            }
            //-----是否满足输入运算符的条件--end-----
        }
//控制运算数的位数
        eye_left_Button.setOnClickListener {
            playClickSound()
            numberOfDigits++
            if (numberOfDigits > 7) {
                numberOfDigits = 1
            }
            generateNumbers()
        }
        //点击左上角图标退出程序
        titleIcon.setOnClickListener {
            playClickSound()
            finishAffinity()
        }
    }
    //=========================
    // 生成随机数字
    //=========================
    private fun generateNumbers(){
        val maxNumber = 10.toDouble().pow(numberOfDigits).toInt() - 1
        val number1 = Random.nextInt(1,maxNumber+1)
        val number2 = Random.nextInt(1,maxNumber+1)
        leftText.text = number1.toString()
        rightText.text = number2.toString()
    }
    //=========================
    // 数字按钮统一处理
    //=========================
    private fun initNumberButtons(){
        val buttons =
            mapOf(
                button0 to "0",
                button1 to "1",
                button2 to "2",
                button3 to "3",
                button4 to "4",
                button5 to "5",
                button6 to "6",
                button7 to "7",
                button8 to "8",
                button9 to "9"
            )
        buttons.forEach { (button,number)->
            button.setOnClickListener {
                tvInput.append(number)
                playClickSound()
            }
        }
    }
    //=========================
    // 按钮缩放动画
    //=========================
    @SuppressLint("ClickableViewAccessibility")
    private fun addButtonAnimation(
        button:ImageButton
    ){
        button.setOnTouchListener{
                view,event ->
            when(event.actionMasked){
                MotionEvent.ACTION_DOWN -> {
                    view.animate()
                        .scaleX(0.85f)
                        .scaleY(0.85f)
                        .setDuration(80)
                }
                MotionEvent.ACTION_UP,
                MotionEvent.ACTION_CANCEL -> {
                    view.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(80)
                    view.performClick()
                }
            }
            true
        }
    }
    //=========================
    // 判断textview里的文本是完整的算式吗？是，返回计算结果
    //=========================
    fun calculateExpression(textView: TextView): Float? {
        val expression = textView.text.toString()
        // 匹配两个数字，中间一个运算符
        val regex = Regex("""(-?\d+\.?\d*)\s*([+\-×÷])\s*(-?\d+\.?\d*)""")
        val match = regex.matchEntire(expression)
        // 如果不是完整表达式，返回null
        if (match == null) {
            return null
        }
        val number1 = match.groupValues[1].toFloat()
        val operator = match.groupValues[2]
        val number2 = match.groupValues[3].toFloat()
        return when(operator) {
            "+" -> number1 + number2
            "-" -> number1 - number2
            "×" -> number1 * number2
            "÷" -> {
                if (number2 != 0f) {
                    number1 / number2
                } else {
                    null
                }
            }
            else -> null
        }
    }
    //=========================
    // 点击声音
    //=========================
    private fun playClickSound(){
        soundPool.play(
            clickSound,
            0.2f,
            0.2f,
            0,
            0,
            1f
        )
    }
    //=========================
    // 成功声音
    //=========================
    private fun playSuccessSound(){
        soundPool.play(
            successSound,
            1f,
            1f,
            0,
            0,
            1f
        )
    }
    //=========================
    // 失败声音
    //=========================
    private fun playFailSound(){
        soundPool.play(
            failSound,
            1.2f,
            1.2f,
            0,
            0,
            1f
        )
    }
    //=========================
    // 释放资源
    //=========================
    override fun onDestroy(){
        super.onDestroy()
        soundPool.release()
    }
}