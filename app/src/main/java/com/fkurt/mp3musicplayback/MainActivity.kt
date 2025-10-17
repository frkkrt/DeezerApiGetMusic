package com.fkurt.mp3musicplayback

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.fkurt.mp3musicplayback.ui.theme.Mp3MusicPlayBackTheme
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ OkHttp ayarları
        val client = OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()

        // ✅ Retrofit oluştur
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.deezer.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()

        // ✅ API interface'ini oluştur
        val api = retrofit.create(DeezerApi::class.java)

        // ✅ Repository ve ViewModel oluştur
        val repo = MusicRepository(api)
        val vm = MusicViewModel(repo)

        // ✅ ViewModel'den şarkı verilerini yükle
        vm.loadTracks()

        // ✅ UI
        setContent {
            Mp3MusicPlayBackTheme {
                val tracks by vm.tracks.collectAsState()
                MusicScreen(context = this, tracks = tracks)
            }
        }
    }
}