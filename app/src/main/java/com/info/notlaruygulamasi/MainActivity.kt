package com.info.notlaruygulamasi

import android.content.Intent
import android.os.Bundle
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.info.notlaruygulamasi.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var notlarListe: ArrayList<Notlar>
    private lateinit var adapter: NotlarAdapter

    private lateinit var refNotlar: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()


        binding.toolbar.title = "Notlar Uygulaması"
        setSupportActionBar(binding.toolbar)

        binding.rv.setHasFixedSize(true)
        binding.rv.layoutManager = LinearLayoutManager(this)

        val db = FirebaseDatabase.getInstance()
        refNotlar = db.getReference("notlar")

        notlarListe = ArrayList()

        adapter = NotlarAdapter(this, notlarListe)
        binding.rv.adapter = adapter

        tumNotlar()

        binding.fab.setOnClickListener {
            startActivity(Intent(this@MainActivity, NotKayitActivity::class.java))
        }

        onBackPressedDispatcher.addCallback(this) {
            val intent = Intent(Intent.ACTION_MAIN)
            intent.addCategory(Intent.CATEGORY_HOME)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
        }
    }

    fun tumNotlar() {
        refNotlar.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(d: DataSnapshot) {

                notlarListe.clear()
                var toplam = 0
                for (c in d.children) {
                    val not = c.getValue(Notlar::class.java)

                    if (not != null) {
                        not.not_id = c.key
                        notlarListe.add(not)

                        toplam += (not.not1!! + not.not2!!) / 2
                    }
                }
                adapter.notifyDataSetChanged()

                if (toplam != 0) {
                    binding.toolbar.subtitle = "Ortalama : ${toplam / notlarListe.size}"
                }
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })
    }
}
