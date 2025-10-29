package com.example.texteditor

import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity(), View.OnClickListener {
    private var mTextSize = 20f
    private lateinit var mEdit: EditText
    private lateinit var tSize: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        mEdit = findViewById(R.id.edit_text)
        tSize = findViewById(R.id.size)

        val buttonB = findViewById<ToggleButton>(R.id.button_b)
        val buttonI = findViewById<ToggleButton>(R.id.button_i)
        val buttonSans = findViewById<RadioButton>(R.id.button_sans)
        val buttonSer = findViewById<RadioButton>(R.id.button_serif)
        val buttonMono = findViewById<RadioButton>(R.id.button_mono)
        val buttonPlus = findViewById<Button>(R.id.button_plus)
        val buttonMinus = findViewById<Button>(R.id.button_minus)
        val buttonBlack = findViewById<Button>(R.id.black)
        val buttonRed = findViewById<Button>(R.id.red)
        val buttonBlue = findViewById<Button>(R.id.blue)
        val buttonGreen = findViewById<Button>(R.id.green)
        val buttonPurple = findViewById<Button>(R.id.purple)
        val buttonOrange = findViewById<Button>(R.id.orange)
        val buttonGray = findViewById<Button>(R.id.gray)

        buttonB.setOnClickListener(this)
        buttonI.setOnClickListener(this)
        buttonSans.setOnClickListener(this)
        buttonSer.setOnClickListener(this)
        buttonMono.setOnClickListener(this)
        buttonPlus.setOnClickListener(this)
        buttonMinus.setOnClickListener(this)
        buttonBlack.setOnClickListener(this)
        buttonRed.setOnClickListener(this)
        buttonBlue.setOnClickListener(this)
        buttonGreen.setOnClickListener(this)
        buttonPurple.setOnClickListener(this)
        buttonOrange.setOnClickListener(this)
        buttonGray.setOnClickListener(this)
    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            R.id.button_b -> when (mEdit.typeface.style) {
                Typeface.ITALIC -> mEdit.setTypeface(mEdit.typeface, Typeface.BOLD_ITALIC)
                Typeface.BOLD_ITALIC -> mEdit.setTypeface(mEdit.typeface, Typeface.ITALIC)
                Typeface.BOLD -> mEdit.typeface = Typeface.create(mEdit.typeface, Typeface.NORMAL)
                else -> mEdit.setTypeface(mEdit.typeface, Typeface.BOLD)
            }

            R.id.button_i -> when (mEdit.typeface.style) {
                Typeface.BOLD -> mEdit.setTypeface(mEdit.typeface, Typeface.BOLD_ITALIC)
                Typeface.BOLD_ITALIC -> mEdit.setTypeface(mEdit.typeface, Typeface.BOLD)
                Typeface.ITALIC -> mEdit.typeface = Typeface.create(mEdit.typeface, Typeface.NORMAL)
                else -> mEdit.setTypeface(mEdit.typeface, Typeface.ITALIC)
            }

            R.id.button_sans -> mEdit.setTypeface(Typeface.SANS_SERIF, mEdit.typeface.style)
            R.id.button_serif -> mEdit.setTypeface(Typeface.SERIF, mEdit.typeface.style)
            R.id.button_mono -> mEdit.setTypeface(Typeface.MONOSPACE, mEdit.typeface.style)

            R.id.button_plus -> {
                if (mTextSize <= 72) mTextSize += 2f
                mEdit.textSize = mTextSize
                tSize.text = mTextSize.toInt().toString()
            }

            R.id.button_minus -> {
                if (mTextSize >= 10) mTextSize -= 2f
                mEdit.textSize = mTextSize
                tSize.text = mTextSize.toInt().toString()
            }

            R.id.black -> mEdit.setTextColor(ContextCompat.getColor(this, R.color.black))
            R.id.red -> mEdit.setTextColor(ContextCompat.getColor(this, R.color.red))
            R.id.blue -> mEdit.setTextColor(ContextCompat.getColor(this, R.color.blue))
            R.id.green -> mEdit.setTextColor(ContextCompat.getColor(this, R.color.green))
            R.id.purple -> mEdit.setTextColor(ContextCompat.getColor(this, R.color.purple))
            R.id.orange -> mEdit.setTextColor(ContextCompat.getColor(this, R.color.orange))
            R.id.gray -> mEdit.setTextColor(ContextCompat.getColor(this, R.color.gray))
        }
    }
}