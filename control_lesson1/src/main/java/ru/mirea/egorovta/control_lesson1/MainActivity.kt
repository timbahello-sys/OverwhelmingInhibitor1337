package ru.mirea.egorovta.control_lesson1

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val textViewName: TextView = findViewById(R.id.textViewName)
        val editTextName: EditText = findViewById(R.id.editTextName)
        val editTextPhone: EditText = findViewById(R.id.editTextPhone)
        val editTextEmail: EditText = findViewById(R.id.editTextEmail)
        val buttonSave: Button = findViewById(R.id.buttonSave)
        val checkBox: CheckBox = findViewById(R.id.checkBox)
        val imageView: ImageView = findViewById(R.id.imageView)
        textViewName.text = "Полное имя:"
        editTextName.hint = "Введите полное имя"
        editTextPhone.hint = "+7 XXX XXX-XX-XX"
        editTextEmail.setText("user@example.com")
        buttonSave.text = "Сохранить изменения"
        checkBox.isChecked = true
        imageView.setImageResource(android.R.drawable.ic_dialog_info)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}