package com.ailenezareti.panelnext.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.ailenezareti.panelnext.databinding.FragmentZonesBinding
import com.ailenezareti.panelnext.network.ApiClient
import kotlinx.coroutines.launch

class ZonesFragment : Fragment() {

    private var _binding: FragmentZonesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentZonesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnRefreshZones.setOnClickListener {
            loadZones()
        }

        loadZones()
    }

    private fun loadZones() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val zones = ApiClient.api.getZones()
                val text = if (zones.isEmpty()) {
                    "Hələ zona yaradılmayıb."
                } else {
                    zones.joinToString("\n\n") { zone ->
                        buildString {
                            append("📍 ")
                            append(zone.name ?: "Zona")
                            append("\n")
                            append("Radius: ")
                            append(zone.radius ?: 0)
                            append(" m")
                        }
                    }
                }
                binding.tvZones.text = text
            } catch (e: Exception) {
                binding.tvZones.text = "Zona məlumatları yüklənmədi."
                Toast.makeText(
                    requireContext(),
                    "Server bağlantısını yoxla",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
