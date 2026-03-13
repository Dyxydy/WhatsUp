package com.mathys.whatsup

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.mathys.whatsup.databinding.FragmentLogInBinding
import com.mathys.whatsup.databinding.FragmentSplashBinding

class LogInFragment : Fragment() {

    lateinit var binding : FragmentLogInBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentLogInBinding.inflate(layoutInflater)
        binding.btnContinue.setOnClickListener {
            val number = binding.etNumber.text.toString()
            if (number.length == 0 || number.length != 10) {
                Toast.makeText(requireContext(), "Entrez un numéro valide", Toast.LENGTH_SHORT).show()
            } else {
                val bundle = Bundle()
                bundle.putString("numéro", number)
                findNavController().navigate(R.id.action_logInFragment_to_OTPFragment)
            }
        }
        return binding.root
    }

}