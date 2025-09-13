package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.ui.theme.Homepage
class MainActivity : AppCompatActivity() {
    lateinit var EmailAddress: EditText
    lateinit var Password: EditText
    lateinit var continueBtn: Button
    lateinit var showHide: ImageButton

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout)

        EmailAddress = findViewById(R.id.EmailAddress)
        Password = findViewById(R.id.Password)
        continueBtn = findViewById(R.id.continueBtn)
        showHide = findViewById(R.id.showHide)

        showHide.setOnClickListener {
            if (isPasswordVisible) {
                Password.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                showHide.setImageResource(R.drawable.icons8_closed_eye_50)
                isPasswordVisible = false
            }
            else{
                Password.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                showHide.setImageResource(R.drawable.icons8_eye_50)
                isPasswordVisible = true
            }
            Password.setSelection(Password.text.length)
        }

        continueBtn.setOnClickListener {
            if (EmailAddress.text.toString().isEmpty() || Password.text.toString().isEmpty()) {
                AlertDialog.Builder(this)
                    .setTitle("Warning")
                    .setMessage("Please fill all the fields")
                    .setPositiveButton("OK") { _, _ -> }
                    .show()
                return@setOnClickListener
            }
                val intent = Intent(this, Homepage::class.java)
                intent.putExtra("USERNAME_KEY", EmailAddress.text.toString())
                startActivity(intent)

        }
    }
}
