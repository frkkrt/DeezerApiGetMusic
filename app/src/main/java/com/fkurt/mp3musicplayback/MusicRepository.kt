package com.fkurt.mp3musicplayback

class MusicRepository(private val api: DeezerApi) {
    suspend fun getTracks() = api.getTopTracks().data
}