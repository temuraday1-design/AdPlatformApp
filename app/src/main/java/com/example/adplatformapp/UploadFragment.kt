package com.example.adplatformapp

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class UploadFragment : Fragment() {

    private var imageUri: Uri? = null
    private val PICK_IMAGE = 100

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_upload, container, false)

        val contentEt = view.findViewById<EditText>(R.id.editTextContent)
        val pickImageBtn = view.findViewById<Button>(R.id.buttonPickImage)
        val imagePreview = view.findViewById<ImageView>(R.id.imagePreview)
        val postBtn = view.findViewById<Button>(R.id.buttonPost)

        val db = (activity as MainActivity).db
        val postDao = db.postDao()

        // Сурет таңдау
        pickImageBtn.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent, PICK_IMAGE)
        }

        postBtn.setOnClickListener {
            val content = contentEt.text.toString()
            if (content.isNotEmpty()) {
                CoroutineScope(Dispatchers.IO).launch {
                    val post = Post(
                        userId = 1, // Мұнда тіркелген қолданушының ID-сын қосуға болады
                        content = content,
                        imageUrl = imageUri?.toString()
                    )
                    postDao.insert(post)
                    activity?.runOnUiThread {
                        Toast.makeText(context, "Пост жарияланды!", Toast.LENGTH_SHORT).show()
                        // HomeFragment-ке ауысу
                        (activity as MainActivity).openFragment(HomeFragment())
                    }
                }
            } else {
                Toast.makeText(context, "Мәтін енгізіңіз!", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE && resultCode == Activity.RESULT_OK) {
            imageUri = data?.data
            view?.findViewById<ImageView>(R.id.imagePreview)?.setImageURI(imageUri)
        }
    }
}
