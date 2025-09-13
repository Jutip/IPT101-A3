package com.example.myapplication.ui.theme

import android.content.Intent
import android.os.Bundle
import androidx.drawerlayout.widget.DrawerLayout
import androidx.core.view.GravityCompat
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication.MainActivity
import com.example.myapplication.R
import com.google.android.material.navigation.NavigationView

class Homepage : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var notbutn: ImageButton
    private lateinit var menubtn: ImageButton
    private lateinit var logoutButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_homepage)

        drawerLayout = findViewById(R.id.drawerLayout)
        navigationView = findViewById(R.id.NavigationView)
        notbutn = findViewById(R.id.notbutn)
        menubtn = findViewById(R.id.menubtn)

        val textView: TextView = findViewById(R.id.Welcome)
        val EmailAddress = intent.getStringExtra("USERNAME_KEY")
        textView.text = "Ask some questions, $EmailAddress"

        menubtn.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.END)
        }

        val headerView = navigationView.getHeaderView(0)
        logoutButton = headerView.findViewById(R.id.logout_btn)
        logoutButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
            drawerLayout.closeDrawer(GravityCompat.END)
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawerLayout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}