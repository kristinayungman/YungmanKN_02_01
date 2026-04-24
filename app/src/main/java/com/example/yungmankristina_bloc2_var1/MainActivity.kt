package com.example.yungmankristina_bloc2_var1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
    fun go_calk(view: View)
    {
        val login = findViewById<EditText>(R.id.log).text.toString().trim()
        val password = findViewById<EditText>(R.id.pass).text.toString().trim()

       if (login.isEmpty()) {
            Snackbar.make(view, "Введите логин!", Snackbar.LENGTH_LONG).show()
            return
        }
        if (password.isEmpty()) {
            Snackbar.make(view, "Введите пароль", Snackbar.LENGTH_LONG).show()
            return
        }

        val prefs = this.getSharedPreferences("myPref", MODE_PRIVATE)
        val savedLogin = prefs.getString("key_log", "")
        val savedPass = prefs.getString("key_pass", "")

        if (savedLogin.isNullOrEmpty() && savedPass.isNullOrEmpty()) {

            prefs.edit()
                .putString("key_log", login)
                .putString("key_pass", password)
                .apply()

            Snackbar.make(view, "Регистрация успешна!", Snackbar.LENGTH_LONG).show()

            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
            finish()
        }

        else {
            if (savedLogin == login && savedPass == password) {
                Snackbar.make(view, "Вход выполнен", Snackbar.LENGTH_LONG).show()

                val intent = Intent(this, SecondActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Snackbar.make(view, "Неверный логин или пароль", Snackbar.LENGTH_LONG).show()
                return
            }
        }
    }
}