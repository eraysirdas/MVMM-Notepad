package com.example.notepadwidthmvmm

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.notepadwidthmvmm.databinding.NoteRowBinding

class NoteAdapter (private val noteList: ArrayList<Note>,
                   val noteClickDeleteInterface: NoteClickDeleteInterface,
                   val noteClickInterface: NoteClickInterface
) : RecyclerView.Adapter<NoteAdapter.Viewholder>() {
    class Viewholder(val binding : NoteRowBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): Viewholder {
        val binding = NoteRowBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return Viewholder(binding)
    }

    override fun onBindViewHolder(holder: NoteAdapter.Viewholder, position: Int) {
        val notes = noteList[position]
        holder.binding.tvTitle.text=notes.noteTitle
        holder.binding.tvDescription.text=notes.noteDesc
        holder.binding.tvDate.text=notes.noteDate

        holder.binding.btnDelete.setOnClickListener {
            noteClickDeleteInterface.onDeleteIconClick(notes)
        }

        holder.itemView.setOnClickListener {
            noteClickInterface.oneNoteClick(notes)
        }
    }

    override fun getItemCount(): Int {
        return noteList.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun updateList(newList : List<Note>){
        noteList.clear()
        noteList.addAll(newList)
        notifyDataSetChanged()
    }
}


interface NoteClickInterface {
    fun oneNoteClick(note: Note)

}

interface NoteClickDeleteInterface {
    fun onDeleteIconClick(note: Note)
}
