package com.example.projectharish55 // Change the 4 to 55 here // <--- MAKE SURE THIS MATCHES YOUR PROJECT

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson

// 1. Data classes go OUTSIDE the MainActivity class
data class FormConfig(val fields: List<FormField>)
data class FormField(val type: String, val label: String)

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val container = findViewById<LinearLayout>(R.id.formContainer)

        // 2. Read JSON from Assets
        val jsonString = assets.open("form_config.json").bufferedReader().use { it.readText() }
        val config = Gson().fromJson(jsonString, FormConfig::class.java)

        // 3. Create views dynamically
        config.fields.forEach { field ->
            when (field.type) {
                "text" -> {
                    val editText = EditText(this)
                    editText.hint = field.label
                    container.addView(editText)
                }
                "checkbox" -> {
                    val checkBox = CheckBox(this)
                    checkBox.text = field.label
                    container.addView(checkBox)
                }
            }
        }
    }
}