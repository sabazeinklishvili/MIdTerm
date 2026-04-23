package com.example.midterm

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class InputFragment : Fragment() {
    private lateinit var salaryEditText: EditText
    private lateinit var rentEditText: EditText
    private lateinit var foodEditText: EditText
    private lateinit var calculateButton: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        salaryEditText = view.findViewById(R.id.sb_edit_salary)
        rentEditText = view.findViewById(R.id.sb_edit_rent)
        foodEditText = view.findViewById(R.id.sb_edit_food)
        calculateButton = view.findViewById(R.id.sb_button_calculate)

        calculateButton.setOnClickListener {
            val salary = salaryEditText.text.toString().toDoubleOrNull()
            val rent = rentEditText.text.toString().toDoubleOrNull()
            val food = foodEditText.text.toString().toDoubleOrNull()

            if (salary == null || rent == null || food == null) {
                Toast.makeText(requireContext(), "Please enter valid numbers.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val bundle = Bundle().apply {
                putDouble(ResultFragment.ARG_SALARY, salary)
                putDouble(ResultFragment.ARG_RENT, rent)
                putDouble(ResultFragment.ARG_FOOD, food)
            }

            parentFragmentManager.beginTransaction()
                .replace(R.id.sb_input_fragment_container, ResultFragment().apply { arguments = bundle })
                .addToBackStack(null)
                .commit()
        }
    }
}
