package com.localfoodreviews.app.ui

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth
import com.localfoodreviews.app.R
import com.localfoodreviews.app.databinding.FragmentLoginBinding
import com.localfoodreviews.app.util.show
import com.localfoodreviews.app.util.textValue

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val auth = FirebaseAuth.getInstance()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (auth.currentUser != null) {
            goToFeed()
            return
        }
        binding.loginButton.setOnClickListener { login() }
        binding.createAccountLink.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_registerFragment)
        }
    }

    private fun login() {
        val email = binding.emailInput.textValue()
        val password = binding.passwordInput.textValue()
        binding.emailInput.error = null
        binding.passwordInput.error = null
        when {
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> binding.emailInput.error = "Enter a valid email address."
            password.isBlank() -> binding.passwordInput.error = "Password is required."
            else -> {
                setLoading(true)
                auth.signInWithEmailAndPassword(email, password)
                    .addOnSuccessListener { goToFeed() }
                    .addOnFailureListener { error ->
                        setLoading(false)
                        binding.message.text = error.localizedMessage ?: "Sign-in failed. Please try again."
                        binding.message.show(true)
                    }
            }
        }
    }

    private fun goToFeed() {
        if (!isAdded) return
        findNavController().navigate(R.id.feedFragment, null,
            androidx.navigation.NavOptions.Builder().setPopUpTo(R.id.loginFragment, true).build())
    }

    private fun setLoading(loading: Boolean) {
        binding.loginButton.isEnabled = !loading
        binding.progress.show(loading)
        if (loading) binding.message.show(false)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
