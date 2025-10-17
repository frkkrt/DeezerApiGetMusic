package com.fkurt.mp3musicplayback

import retrofit2.http.GET

interface DeezerApi {
    @GET("chart/0/tracks")
    suspend fun getTopTracks(): TrackResponse
}