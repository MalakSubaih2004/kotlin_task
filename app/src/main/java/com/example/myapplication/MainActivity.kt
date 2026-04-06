package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val screen = 3

            when (screen) {
                1 -> StartScreen()
                2 -> HomeScreen()
                3 -> CartScreen1()

            }
        }
    }
}