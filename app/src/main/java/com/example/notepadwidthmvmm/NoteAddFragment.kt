package com.example.notepadwidthmvmm

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.notepadwidthmvmm.databinding.FragmentNoteAddBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class NoteAddFragment : Fragment() {
    private var _binding: FragmentNoteAddBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: NoteViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentNoteAddBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[NoteViewModel::class.java]

        binding.btnSave.setOnClickListener {
            saveNote()
        }

    }


    private fun saveNote() {
        val title = binding.etTitle.text.toString()
        val description = binding.etDescription.text.toString()

        if (title.isEmpty()) {
            Toast.makeText(requireContext(), "Lütfen başlık girin", Toast.LENGTH_SHORT).show()
            return
        }

        if (description.isEmpty()) {
            Toast.makeText(requireContext(), "Lütfen açıklama girin", Toast.LENGTH_SHORT).show()
            return
        }

        // Tarih formatı
        val dateFormat = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
        val currentDate = dateFormat.format(Date())

        // Yeni not oluştur
        val note = Note(title, description, currentDate)

        // ViewModel ile kaydet
        viewModel.addNote(note)

        Toast.makeText(requireContext(), "Not kaydedildi", Toast.LENGTH_SHORT).show()

        // Geri dön
        findNavController().navigate(R.id.action_noteAddFragment_to_noteListFragment)

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}


