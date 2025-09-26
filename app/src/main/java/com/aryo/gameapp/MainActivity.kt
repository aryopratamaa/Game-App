package com.aryo.gameapp

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    private lateinit var img: ImageView
    private lateinit var btnCek: Button
    private lateinit var editText: EditText
    private lateinit var txtFeedback: TextView
    private lateinit var btnNext: Button
    private lateinit var cardImage: CardView

    private lateinit var txtSoalIndicator: TextView


    private val soal = listOf(
        Pair(R.drawable.bat, "Bat"),
        Pair(R.drawable.cat, "Cat"),
        Pair(R.drawable.hat, "Hat"),
        Pair(R.drawable.mat, "Mat"),
        Pair(R.drawable.rat, "Rat"),
        Pair(R.drawable.printer, "Printer"),
        Pair(R.drawable.keyboard, "Keyboard"),
        Pair(R.drawable.mouse, "Mouse"),
        Pair(R.drawable.monitor, "Monitor"),
        Pair(R.drawable.cpu, "Cpu")
    )

    private var currentSoalIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        img = findViewById(R.id.img)
        btnCek = findViewById(R.id.btnCek)
        editText = findViewById(R.id.editText)
        txtFeedback = findViewById(R.id.txtFeedback)
        btnNext = findViewById(R.id.btnNext)
        cardImage = findViewById(R.id.cardImage)
        txtSoalIndicator = findViewById(R.id.txtSoalIndicator)


        tampilkanSoal()

        btnCek.setOnClickListener {
            cekJawaban()
        }

        btnNext.setOnClickListener {
            nextSoal()
        }
    }

    private fun tampilkanSoal() {
        if (currentSoalIndex < soal.size) {
            val (gambar, _) = soal[currentSoalIndex]
            img.setImageResource(gambar)
            editText.setText("")
            txtFeedback.visibility = View.GONE
            btnNext.visibility = View.GONE
            btnCek.visibility = View.VISIBLE
            editText.isEnabled = true
            txtSoalIndicator.text = "Soal ${currentSoalIndex + 1} dari ${soal.size}"
            txtSoalIndicator.visibility = View.VISIBLE
        } else {
            Toast.makeText(this, "Semua soal telah dijawab", Toast.LENGTH_SHORT).show()
            img.visibility = View.GONE
            editText.visibility = View.GONE
            cardImage.visibility = View.GONE
            btnCek.visibility = View.GONE
            txtSoalIndicator.visibility = View.GONE
            txtFeedback.visibility = View.VISIBLE
            txtFeedback.text = "Selamat!\nAnda telah menyelesaikan permainan."
            txtFeedback.textSize = 20f
            txtFeedback.textAlignment = View.TEXT_ALIGNMENT_CENTER
            txtFeedback.setPadding(0, 1200, 0, 0)
            txtFeedback.setTextColor(Color.BLUE)
            btnNext.visibility = View.GONE
        }
    }


    private fun cekJawaban() {
        val jawabanUser = editText.text.toString()
        val (_, jawabanBenar) = soal[currentSoalIndex]

        txtFeedback.visibility = View.VISIBLE
        if (jawabanUser.equals(jawabanBenar, ignoreCase = true)) {
            txtFeedback.text = "Jawaban Benar"
            txtFeedback.setTextColor(Color.GREEN)
            btnNext.visibility = View.VISIBLE
            btnCek.visibility = View.GONE
            editText.isEnabled = false
        } else {
            txtFeedback.text = "Jawaban salah, silahkan coba lagi!"
            txtFeedback.setTextColor(Color.RED)
        }
    }

    private fun nextSoal() {
        currentSoalIndex++
        tampilkanSoal()
    }
}
