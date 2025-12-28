package com.info.notlaruygulamasi

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.info.notlaruygulamasi.databinding.ActivityDetayBinding

class DetayActivity : AppCompatActivity() {
    private lateinit var not: Notlar
    private lateinit var refNotlar: DatabaseReference
    private lateinit var binding: ActivityDetayBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetayBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()

        binding.toolbarNotDetay.title = "Not Detay"
        setSupportActionBar(binding.toolbarNotDetay)

        val db = FirebaseDatabase.getInstance()
        refNotlar = db.getReference("notlar")

        not = intent.getSerializableExtra("nesne") as Notlar

        binding.editTextDetayDers.setText(not.ders_adi)
        binding.editTextDetayNot1.setText((not.not1).toString())
        binding.editTextDetayNot2.setText((not.not2).toString())


    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater?.inflate(R.menu.toolbar_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {
            R.id.action_sil -> {
                Snackbar.make(
                    binding.toolbarNotDetay,
                    "Not Silinsin mi?",
                    Snackbar.LENGTH_SHORT
                )
                    .setAction("Evet") {
                        refNotlar.child(not.not_id!!).removeValue()

                        startActivity(Intent(this@DetayActivity, MainActivity::class.java))
                        finish()
                    }.show()
                return true
            }

            R.id.action_duzenle -> {
                Snackbar.make(
                    binding.toolbarNotDetay,
                    "Not Duzenlendi",
                    Snackbar.LENGTH_SHORT
                )
                    .setAction("Evet")
                    {
                        val ders_adi = binding.editTextDetayDers.text.toString().trim()
                        val not1 = binding.editTextDetayNot1.text.toString().trim().toString()
                        val not2 = binding.editTextDetayNot2.text.toString().trim().toString()

                        if (TextUtils.isEmpty(ders_adi)) {
                            Snackbar.make(
                                binding.toolbarNotDetay,
                                "Ders Adi Giriniz",
                                Snackbar.LENGTH_SHORT
                            )
                                .show()
                            return@setAction
                        }

                        if (TextUtils.isEmpty(not1)) {
                            Snackbar.make(
                                binding.toolbarNotDetay,
                                "1.Notu Giriniz",
                                Snackbar.LENGTH_SHORT
                            )
                                .show()
                            return@setAction
                        }

                        if (TextUtils.isEmpty(not2)) {
                            Snackbar.make(
                                binding.toolbarNotDetay,
                                "2.Notu Giriniz",
                                Snackbar.LENGTH_SHORT
                            )
                                .show()
                            return@setAction
                        }

                        val bilgiler = HashMap<String, Any>()
                        bilgiler.put("ders_adi", ders_adi)
                        bilgiler.put("not1", not1.toInt())
                        bilgiler.put("not2", not2.toInt())


                        refNotlar.child(not.not_id!!)
                            .updateChildren(bilgiler)


                        startActivity(Intent(this@DetayActivity, MainActivity::class.java))
                        finish()
                    }.show()
                return true
            }

            else -> return false
        }
        return super.onOptionsItemSelected(item)
    }
}