package com.gregory.apptarea

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.Navigation
import com.gregory.apptarea.databinding.FragmentSportsSeleccionBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [sportsSeleccionFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class sportsSeleccionFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private lateinit var binding: FragmentSportsSeleccionBinding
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
        binding = FragmentSportsSeleccionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //args dek abterior fragment
        val phoneNumber = arguments?.getString("phoneNumber")
        val dateOfBirth = arguments?.getString("dateOfBirth")
        val userName = arguments?.getString("userName")
        val password = arguments?.getString("password")


        binding.btnContinue.setOnClickListener {
            val args = Bundle()
            args.putString("phoneNumber", phoneNumber)
            args.putString("dateOfBirth", dateOfBirth)
            args.putString("userName", userName)
            args.putString("password", password)
            args.putBoolean("padel", binding.checkboxPadel.isChecked())
            args.putBoolean("tenis", binding.checkboxTenis.isChecked())
            args.putBoolean("basquet", binding.checkboxBasquet.isChecked())
            args.putBoolean("futbol", binding.checkboxFutbol.isChecked())
            val navController = Navigation.findNavController(view)
            navController.navigate(R.id.action_sportsSeleccionFragment_to_summaryFragment, args)
        }
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment sportsSeleccionFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            sportsSeleccionFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}