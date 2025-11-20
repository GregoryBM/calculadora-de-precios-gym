package com.gregory.apptarea

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation
import com.gregory.apptarea.databinding.FragmentSummaryBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [summaryFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class summaryFragment : Fragment() {
    private lateinit var binding: FragmentSummaryBinding

    // TODO: Rename and change types of parameters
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
        // Inflate the layout for this fragment
        binding = FragmentSummaryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var totalPrice = 0

        binding.textUserName.append(arguments?.getString("userName"))

        binding.textDateOfBirth.append(arguments?.getString("dateOfBirth"))

        if (arguments?.getBoolean("padel") == false && arguments?.getBoolean("tenis") == false && arguments?.getBoolean(
                "basquet"
            ) == false && arguments?.getBoolean("futbol") == false
        ) {
            binding.textDeports.append("Pendiente de especificar")
        }

        if (arguments?.getBoolean("padel") == true) {
            binding.textDeports.append("Padel  ")
            totalPrice += 70
        }
        if (arguments?.getBoolean("tenis") == true) {
            binding.textDeports.append("Tenis  ")
            totalPrice += 60
        }
        if (arguments?.getBoolean("basquet") == true) {
            binding.textDeports.append("Baloncesto  ")
            totalPrice += 40
        }
        if (arguments?.getBoolean("futbol") == true) {
            binding.textDeports.append("Fútbol")
            totalPrice += 30
        }


        //Cambiamos apartado precio
        if (totalPrice == 0) {
            binding.textCuote.setText("")
        } else {
            binding.textCuote.append("$totalPrice €/mes")
        }


        binding.btnRegreso.setOnClickListener {
            val navController = Navigation.findNavController(view)

            navController.navigate(R.id.action_summaryFragment_to_personalDataFragment)
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment summaryFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            summaryFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}