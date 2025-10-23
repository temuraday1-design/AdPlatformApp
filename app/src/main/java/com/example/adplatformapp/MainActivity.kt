package com.example.adplatformapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.room.Room

class MainActivity : AppCompatActivity() {

    // Room дерекқоры қолжетімді барлық фрагменттерге
    lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // activity_main.xml ішінде fragmentContainer болуы керек

        // Room дерекқорын инициализациялау
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "social_database"
        ).build()

        // Бастапқы фрагмент – Login
        openFragment(LoginFragment())
    }

    // Фрагменттерді ауыстыруға арналған функция
    fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment) // activity_main.xml-де FrameLayout немесе FragmentContainerView керек
            .commit()
    }
}
