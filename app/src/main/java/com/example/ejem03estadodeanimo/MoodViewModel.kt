package com.example.ejem03estadodeanimo

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MoodViewModel : ViewModel() {
    private val _emoji = MutableLiveData("\uD83D\uDE10")
    val emoji: LiveData<String> get() = _emoji

    private val _color = MutableLiveData("#FFFFFF")
    val color: LiveData<String> get() = _color

    fun cambiarModo(feliz: Boolean){
        if (feliz){
            _emoji.value="\uD83D\uDE00"; _color.value="#FFEB3B"
        }else{
            _emoji.value="\uD83D\uDE21"; _color.value="F44336"
        }
    }
}