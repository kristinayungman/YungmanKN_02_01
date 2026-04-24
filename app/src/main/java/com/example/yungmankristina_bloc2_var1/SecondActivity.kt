package com.example.yungmankristina_bloc2_var1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
    }
    fun go_three(view: View) {
        val figura = findViewById<EditText>(R.id.fig).text.toString().trim()
        val dann = findViewById<EditText>(R.id.dan).text.toString().trim()

        if (figura.isEmpty()) {
            Snackbar.make(view, "Выберите фигуру!", Snackbar.LENGTH_LONG).show()
            return
        }
        if (dann.isEmpty()) {
            Snackbar.make(view, "Введите данные", Snackbar.LENGTH_LONG).show()
            return
        }
        val intent = Intent(this, FierdActivity::class.java)
        startActivity(intent)
        finish()
    }
}