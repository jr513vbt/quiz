package com.example.myquizapp

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.AdaptiveIconDrawable
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.View.OnClickListener
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import com.example.myquizapp.Result
import kotlinx.android.synthetic.main.activity_quiz_question.btn_submit
import kotlinx.android.synthetic.main.activity_quiz_question.iv_image
import kotlinx.android.synthetic.main.activity_quiz_question.progressBar
import kotlinx.android.synthetic.main.activity_quiz_question.tvOptionOne
import kotlinx.android.synthetic.main.activity_quiz_question.tvOptionTwo
import kotlinx.android.synthetic.main.activity_quiz_question.tvOptionThree
import kotlinx.android.synthetic.main.activity_quiz_question.tvOptionFour
import kotlinx.android.synthetic.main.activity_quiz_question.tvQuestion
import kotlinx.android.synthetic.main.activity_quiz_question.tv_progress


abstract class QuizQuestionActivity : AppCompatActivity(),View.OnClickListener {

    private var mCurrentPosition: Int = 1
    private var mQuestionList: ArrayList<Question>? = null
    private var mSelectedOptionPosition : Int = 0
    private var mCorrectAnswers: Int = 0
    private var lastChose: Boolean = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz_question)
        val questionList = Constants.getQuestions()
            mQuestionList = questionList

//            Log.i("ctu", "${questionList.size}")
        setQuestion()
        tvOptionOne.setOnClickListener(this)
        tvOptionTwo.setOnClickListener(this)
        tvOptionThree.setOnClickListener(this)
        tvOptionFour.setOnClickListener(this)
        btn_submit.setOnClickListener(this)
    }
    @SuppressLint("SetTextI18n")
    private fun setQuestion(){

        val question = mQuestionList!![mCurrentPosition-1]
        defaultOptionsView()
        if (mCurrentPosition == mQuestionList!!.size){
            btn_submit.text = "FINISH"
        }else{
            btn_submit.text ="SUBMIT"
        }

        progressBar.progress = mCurrentPosition
//        tv_progress.text="$mCurrentPosition"+"/" + progressBar.max

        tvQuestion.text = question!!.question
        iv_image.setImageResource(question.image)
        tvOptionOne.text=question.optionOne
        tvOptionTwo.text=question.optionTwo
        tvOptionThree.text=question.optionThree
        tvOptionFour.text=question.optionFour
    }

    @SuppressLint("SuspiciousIndentation")
    private fun defaultOptionsView(){
        val options = ArrayList<TextView>()
        options.add(0,tvOptionOne)
        options.add(1,tvOptionTwo)
        options.add(2,tvOptionThree)
        options.add(3,tvOptionFour)
        for (option in options){
            option.setTextColor(Color.parseColor("#7A8089"))
            option.typeface= Typeface.DEFAULT
            option.background=ContextCompat.getDrawable(
                this,
                R.drawable.default_border
            )
        }
    }

    override fun onClick(v: View?) {
        when(v?.id){
            R.id.tvOptionOne->{
                selectedOptionView(tvOptionOne,1)
            }
            R.id.tvOptionTwo->{
                selectedOptionView(tvOptionTwo,2)
            }
            R.id.tvOptionThree->{
                selectedOptionView(tvOptionThree,3)
            }
            R.id.tvOptionFour->{
                selectedOptionView(tvOptionFour,4)
            }
            R.id.btn_submit->{
                if(mSelectedOptionPosition == 0){
                    mCurrentPosition ++

                    when{
                        mCurrentPosition <= mQuestionList!!.size ->{
                            setQuestion()
                        }else ->{
                        val intent = Intent(this,Result::class.java)
                        intent.putExtra(Constants.CORRECT_ANSWERS,mCorrectAnswers)
                        intent.putExtra(Constants.TOTAL_QUESTIONS,mQuestionList!!.size)
                        startActivity(intent)
                    }
                    }
                }else{
                    val question = mQuestionList?.get(mCurrentPosition -1)
                    if(question!!.correctAnswer !=mSelectedOptionPosition){
                        answerView(mSelectedOptionPosition,R.drawable.wrong_border)
                    }else{
                        mCorrectAnswers ++

                    }
                    answerView(question.correctAnswer,R.drawable.correct_border)

                    if (mCurrentPosition == mQuestionList!!.size){
                        btn_submit.text= "FINISH"
                    }else{
                        btn_submit.text= "GO TO NEXT QUESTION"
                    }
                    mSelectedOptionPosition = 0

                }

            }
        }
    }

    private fun answerView(answer: Int, drawableView: Int){
        when(answer){
            1->{
                tvOptionOne.background= ContextCompat.getDrawable(
                    this,drawableView
                )
            }
            2->{
                tvOptionTwo.background= ContextCompat.getDrawable(
                    this,drawableView
                )
            }
            3->{
                tvOptionThree.background= ContextCompat.getDrawable(
                    this,drawableView
                )
            }
            4->{
                tvOptionFour.background= ContextCompat.getDrawable(
                    this,drawableView
                )
            }
        }
    }

    private fun selectedOptionView(tv: TextView, selectedOptionNum: Int){
        defaultOptionsView()
        mSelectedOptionPosition= selectedOptionNum
        tv.setTextColor(Color.parseColor("#363A43"))
        tv.setTypeface(tv.typeface, Typeface.BOLD)
        tv.background=ContextCompat.getDrawable(
            this,
            R.drawable.selected_default_border
        )
    }

}
