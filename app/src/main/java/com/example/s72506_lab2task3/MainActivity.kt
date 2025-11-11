package com.example.s72506_lab2task3

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.s72506_lab2task3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinner()
        setupButtonListener()
    }

    private fun setupSpinner() {
        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.countries,
            android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spnCountry.adapter = adapter
    }

    private fun setupButtonListener() {
        binding.btnSubmit.setOnClickListener {
            handleSubmit()
        }
    }

    private fun handleSubmit() {
        val name = binding.editName.text.toString().trim()

        // Validate Name
        if (name.isEmpty()) {
            binding.nameInputLayout.error = "Name required"
            binding.editName.requestFocus()
            return
        } else {
            binding.nameInputLayout.error = null
        }

        // Read Gender from RadioGroup
        val selectedGenderId = binding.rgGender.checkedRadioButtonId
        val gender = if (selectedGenderId != -1) {
            findViewById<RadioButton>(selectedGenderId).text.toString()
        } else {
            "Unspecified"
        }

        // Read other inputs
        val wantsNewsletter = binding.cbNewsletter.isChecked
        val notifyEnabled = binding.switchNotify.isChecked // This will work with regular Switch
        val country = binding.spnCountry.selectedItem.toString()

        // Compose summary
        val summary = """
            Name: $name
            Gender: $gender
            Country: $country
            Newsletter: ${if (wantsNewsletter) "Yes" else "No"}
            Notifications: ${if (notifyEnabled) "On" else "Off"}
        """.trimIndent()

        // Update UI & show toast
        binding.txtResult.text = summary
        Toast.makeText(this, "Submitted!", Toast.LENGTH_SHORT).show()
    }
}