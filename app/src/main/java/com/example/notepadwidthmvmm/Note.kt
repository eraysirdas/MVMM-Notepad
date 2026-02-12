package com.example.notepadwidthmvmm

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class Note (
   val noteTitle: String,
    val noteDesc : String,
    val noteDate : String
){
    @PrimaryKey(autoGenerate = true)
    var id = 0
}