package com.example.tugasuts

import android.R
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// Ganti sesuai dengan package di project-mu

class MainActivity : AppCompatActivity() {
    var username: EditText? = null
    var email: EditText? = null
    var firstName: EditText? = null
    var lastName: EditText? = null
    var password: EditText? = null
    var confirmPassword: EditText? = null
    var btnSubmit: Button? = null
    var btnCancel: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hubungkan elemen XML ke Java
        username = findViewById<EditText?>(R.id.username)
        email = findViewById<EditText?>(R.id.email)
        firstName = findViewById<EditText?>(R.id.firstName)
        lastName = findViewById<EditText?>(R.id.lastName)
        password = findViewById<EditText?>(R.id.password)
        confirmPassword = findViewById<EditText?>(R.id.confirmPassword)
        btnSubmit = findViewById<Button?>(R.id.btnSubmit)
        btnCancel = findViewById<Button?>(R.id.btnCancel)

        // Tombol Kirim
        btnSubmit!!.setOnClickListener(View.OnClickListener { v: View? ->
            val u = username!!.getText().toString().trim { it <= ' ' }
            val e = email!!.getText().toString().trim { it <= ' ' }
            val f = firstName!!.getText().toString().trim { it <= ' ' }
            val l = lastName!!.getText().toString().trim { it <= ' ' }
            val p = password!!.getText().toString()
            val cp = confirmPassword!!.getText().toString()

            // Validasi semua kolom wajib diisi
            if (u.isEmpty() || e.isEmpty() || f.isEmpty() || l.isEmpty() || p.isEmpty() || cp.isEmpty()) {
                Toast.makeText(this@MainActivity, "Semua kolom harus diisi!", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            // Validasi password cocok
            if (p != cp) {
                Toast.makeText(this@MainActivity, "Password tidak sama!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Jika lolos validasi
            val fullName = f + " " + l
            Toast.makeText(
                this@MainActivity,
                "Pendaftaran berhasil!\nSelamat datang, " + fullName,
                Toast.LENGTH_LONG
            ).show()
        })

        // Tombol Batal (reset form)
        btnCancel!!.setOnClickListener(View.OnClickListener { v: View? ->
            username!!.setText("")
            email!!.setText("")
            firstName!!.setText("")
            lastName!!.setText("")
            password!!.setText("")
            confirmPassword!!.setText("")
            Toast.makeText(this@MainActivity, "Form berhasil dikosongkan", Toast.LENGTH_SHORT)
                .show()
        })
    }
}