package com.example.evaluation_formative_06_2742221

import android.graphics.Color
import android.os.Bundle
import android.view.MotionEvent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import android.widget.TextView
import android.view.View
import android.widget.ImageView


import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    var terminatorRougetouche = false
    var terminatorBleutouche = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val ecran : ConstraintLayout = findViewById(R.id.main)

        ecran.setOnTouchListener { view, motionEvent ->

            afficherInfo(motionEvent)

            return@setOnTouchListener true
        }
    }

    private fun afficherInfo(motionEvent: MotionEvent) {
        val affiche : TextView = findViewById(R.id.id_affiche)
       val terminatorBleu : ImageView = findViewById(R.id.imageView)
        terminatorBleu.setColorFilter(Color.BLUE)
        val terminatorRouge : ImageView = findViewById(R.id.imageView2)
        terminatorRouge.setColorFilter(Color.RED)

        val xTouch = motionEvent.x
        val yTouch = motionEvent.y
        var str = ""

        when(motionEvent.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                if(siToucheSurTerminator(terminatorBleu, xTouch, yTouch)){
                    this.terminatorBleutouche = true
                } else if(siToucheSurTerminator(terminatorRouge, xTouch, yTouch)){
                    this.terminatorRougetouche = true
                }
                str += "Action : DOWN, "
            }
            MotionEvent.ACTION_MOVE -> {
                if (this.terminatorBleutouche)
                    bougerTerminator(terminatorBleu, xTouch, yTouch)
                if(this.terminatorRougetouche)
                    bougerTerminator(terminatorRouge, xTouch, yTouch)
                str += "Action: MOVE, "
            }
            MotionEvent.ACTION_UP -> {
                this.terminatorBleutouche = false
                this.terminatorRougetouche = false
                str += "Action: UP"
            }
            else -> str += "???"
        }
        str += "Action : DOWN, X: $xTouch, Y: $yTouch"
        affiche.text = str
    }

    private fun siToucheSurTerminator(terminator:  ImageView, xTouch: Float, yTouch: Float): Boolean {
        return (xTouch >= terminator.x && xTouch <= terminator.x + terminator.width
                && yTouch >= terminator.y && yTouch <= terminator.y + terminator.height)
    }

    private fun bougerTerminator(terminator: ImageView, xTouch: Float, yTouch: Float) {
        terminator.x = xTouch - terminator.width/ 2
        terminator.y = yTouch - terminator.height/ 2
    }
}
