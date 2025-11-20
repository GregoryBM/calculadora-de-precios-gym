package com.gregory.apptarea

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation
import com.gregory.apptarea.databinding.FragmentContactDetailsBinding
import java.util.Calendar

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [ContactDetailsFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ContactDetailsFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private lateinit var binding: FragmentContactDetailsBinding
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentContactDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // fecha de nacimiento con DatePickerDialog
        binding.etDateOfBirth.editText?.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datepicker = DatePickerDialog(
                requireContext(),
                { _, selectedYear, selectedMonth, selectedDay ->
                    val selectedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    binding.etDateOfBirth.editText?.setText(selectedDate)
                },
                year, month, day
            )
            datepicker.show()
        }

        //El botón “Continuar” te redirige a la pantalla de selección de deportes. Solo debe
        //hacerse la redirección si se ha rellenado ambos campos.
        binding.btnContinue.setOnClickListener {
            //args del anterior fragment
            val userName = arguments?.getString("userName")
            val password = arguments?.getString("password")


            val phoneNumber = binding.etPhoneNumber.editText?.text.toString()
            val dateOfBirth = binding.etDateOfBirth.editText?.text.toString()

            if (phoneNumber.isEmpty()) {
                binding.etPhoneNumber.setError("El campo no puede estar vacio")
            }

            if (dateOfBirth.isEmpty()) {
                binding.etDateOfBirth.setError("El campo no puede estar vacio")
            }

            if (phoneNumber.isNotEmpty() && dateOfBirth.isNotEmpty()) {
                val args = Bundle()
                args.putString("phoneNumber", phoneNumber)
                args.putString("dateOfBirth", dateOfBirth)
                args.putString("userName", userName)
                args.putString("password", password)
                val navController = Navigation.findNavController(view)
                navController.navigate(
                    R.id.action_contactDetailsFragment2_to_sportsSeleccionFragment,
                    args
                )
            }
        }
        //El botón “Skip” redirige a la pantalla de resumen.
        binding.btnSkip.setOnClickListener {
            val userName = arguments?.getString("userName")
            val password = arguments?.getString("password")


            val args = Bundle()
            args.putString("phoneNumber", "no especificado")
            args.putString("dateOfBirth", "no especificado")
            args.putString("userName", userName)
            args.putString("password", password)
            args.putBoolean("padel", false)
            args.putBoolean("tenis", false)
            args.putBoolean("basquet", false)
            args.putBoolean("futbol", false)
            val navController = Navigation.findNavController(view)
            navController.navigate(
                R.id.action_contactDetailsFragment2_to_summaryFragment, args
            )
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment ContactDetailsFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ContactDetailsFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}