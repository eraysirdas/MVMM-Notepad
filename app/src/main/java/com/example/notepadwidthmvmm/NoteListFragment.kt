package com.example.notepadwidthmvmm

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notepadwidthmvmm.databinding.FragmentNoteListBinding


class NoteListFragment : Fragment(), NoteClickDeleteInterface, NoteClickInterface {
    private  var _binding: FragmentNoteListBinding? = null
    private  val binding get() = _binding!!
    private  lateinit var viewModel: NoteViewModel
    private  lateinit var noteAdapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentNoteListBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[NoteViewModel::class.java]

        setupRecyclerView()

        viewModel.allNotes.observe(viewLifecycleOwner){notes->
            notes?.let {
                noteAdapter.updateList(it)
            }
        }

        binding.fabAddNote.setOnClickListener {
            findNavController().navigate(R.id.action_noteListFragment_to_noteAddFragment)
        }
    }

     fun setupRecyclerView() {
        noteAdapter = NoteAdapter(ArrayList(),this,this)
        binding.recyclerViewNotes.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter=noteAdapter
        }
    }


    override fun onDeleteIconClick(note: Note) {
        viewModel.deleteNote(note)
    }

    override fun oneNoteClick(note: Note) {

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}