package com.example.lab4

import android.R
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById<View?>(R.id.main),
            OnApplyWindowInsetsListener { v: View?, insets: WindowInsetsCompat? ->
                val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())
                v!!.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            })
    }

    companion object {
        @JvmStatic
        fun main(args: Array<String>) {
            val noteA = Note()
            val noteTonott = Note()

            noteA.title = "Friendly"
            noteA.context = "My friend invited me to play a game."
            noteA.datewrite = "18/07/2025"
            noteA.getsummary()
            noteTonott.title = "For NoT"
            noteTonott.context = "Hey nott you want to join party"
            noteTonott.datewrite = "15/05/2024"
            noteTonott.getsummary()

            val user1 = User()
            val user2 = User()

            user1.fullname = "john"
            user1.email = "smithcampus@gmail.com"
            user1.age = 34
            user1.dateLogin = "05/01/2001"
            user1.Login()
            user1.print()
            user1.Logout()

            user2.fullname = "Tony"
            user2.email = "GruTTony@gmail.com"
            user2.age = 23
            user2.dateLogin = "25/09/2020"
            user2.Login()
            user2.print()
            user2.Logout()
        }
    }
}