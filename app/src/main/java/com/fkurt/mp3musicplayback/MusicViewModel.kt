package com.fkurt.mp3musicplayback

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MusicViewModel(private val repo:MusicRepository) : ViewModel() {
    private val _tracks = MutableStateFlow<List<TrackResponse.Track>>(emptyList())
    val tracks: StateFlow<List<TrackResponse.Track>> = _tracks

    fun loadTracks()
    {
        viewModelScope.launch {
            _tracks.value=repo.getTracks()
        }
    }

}