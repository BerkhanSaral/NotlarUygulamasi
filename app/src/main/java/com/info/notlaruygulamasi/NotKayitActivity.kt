package com.info.notlaruygulamasi

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.info.notlaruygulamasi.databinding.ActivityNotKayitBinding

class NotKayitActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNotKayitBinding
    private lateinit var vt: VeritabaniYardimcisi
    private lateinit var refNotlar: DatabaseReference


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNotKayitBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        vt = VeritabaniYardimcisi(this)


        binding.toolbarNotKayit.title = "Not Kayıt"
        setSupportActionBar(binding.toolbarNotKayit)

        val db = FirebaseDatabase.getInstance()
        refNotlar = db.getReference("notlar")

        binding.buttonKaydet.setOnClickListener {

            val ders_adi = binding.editTextDers.text.toString().trim()
            val not1 = binding.editTextNot1.text.toString().trim().toString()
            val not2 = binding.editTextNot2.text.toString().trim().toString()

            if (TextUtils.isEmpty(ders_adi)) {
                Snackbar.make(binding.toolbarNotKayit, "Ders Adi Giriniz", Snackbar.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(not1)) {
                Snackbar.make(binding.toolbarNotKayit, "1.Notu Giriniz", Snackbar.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            if (TextUtils.isEmpty(not2)) {
                Snackbar.make(binding.toolbarNotKayit, "2.Notu Giriniz", Snackbar.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            val not = Notlar("", ders_adi, not1.toInt(), not2.toInt())

            refNotlar.push().setValue(not)


            startActivity(Intent(this@NotKayitActivity, MainActivity::class.java))
            finish()
        }

    }


}