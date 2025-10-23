package com.example.adplatformapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)

        val nameEt = view.findViewById<EditText>(R.id.editTextName)
        val emailEt = view.findViewById<EditText>(R.id.editTextEmail)
        val registerBtn = view.findViewById<Button>(R.id.buttonRegister)

        val db = (activity as MainActivity).db
        val userDao = db.userDao()

        registerBtn.setOnClickListener {
            val name = nameEt.text.toString()
            val email = emailEt.text.toString()
            if (name.isNotEmpty() && email.isNotEmpty()) {
                CoroutineScope(Dispatchers.IO).launch {
                    userDao.insert(User(name = name, email = email))
                    activity?.runOnUiThread {
                        Toast.makeText(context, "Тіркелдіңіз!", Toast.LENGTH_SHORT).show()
                        // Home экранға ауысу
                        (activity as MainActivity).openFragment(HomeFragment())
                    }
                }
            } else {
                Toast.makeText(context, "Барлық өрістерді толтырыңыз!", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}
