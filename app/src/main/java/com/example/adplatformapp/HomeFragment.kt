package com.example.adplatformapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: PostAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        recyclerView = view.findViewById(R.id.recyclerViewPosts)
        val newPostBtn = view.findViewById<Button>(R.id.buttonNewPost)

        adapter = PostAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(context)

        val db = (activity as MainActivity).db
        val postDao = db.postDao()

        // 🔄 Посттарды шығару
        CoroutineScope(Dispatchers.IO).launch {
            val posts = postDao.getAll()
            withContext(Dispatchers.Main) {
                adapter.submitList(posts)
            }
        }

        // ➕ Жаңа пост қосу
        newPostBtn.setOnClickListener {
            (activity as MainActivity).openFragment(UploadFragment())
        }

        return view
    }
}
