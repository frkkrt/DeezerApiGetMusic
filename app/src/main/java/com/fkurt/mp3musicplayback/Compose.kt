package com.fkurt.mp3musicplayback

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role.Companion.Button
import androidx.compose.ui.semantics.Role.Companion.Image
import androidx.compose.ui.unit.dp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import coil.compose.rememberAsyncImagePainter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MusicScreen(context: Context, tracks: List<TrackResponse.Track>) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        items(tracks) { track ->
            TrackItem(context, track)
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TrackItem(context: Context, track: TrackResponse.Track) {
    val player = remember {
        ExoPlayer.Builder(context).build()
    }

    var isPlaying by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)
        ) {
            // Albüm kapağı
            Image(
                painter = rememberAsyncImagePainter(track.album.cover),
                contentDescription = "Album Cover",
                modifier = Modifier
                    .size(80.dp)
                    .padding(end = 8.dp)
            )

            // Şarkı bilgileri (başlık ve sanatçı)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp)
            ) {
                Text(
                    text = track.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1
                )
                Text(
                    text = track.artist.name,
                    style = MaterialTheme.typography.bodySmall,
                )
            }

            // Play / Pause butonu
            Button(
                onClick = {
                    try {
                        if (!isPlaying) {
                            val mediaItem = MediaItem.fromUri(track.preview)
                            player.setMediaItem(mediaItem)
                            player.prepare()
                            player.play()
                            isPlaying = true
                        } else {
                            player.pause()
                            isPlaying = false
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                },
                modifier = Modifier.height(40.dp)
            ) {
                Text(if (isPlaying) "Pause" else "Play")
            }
        }
    }

    // Hafıza sızıntısını engelle
    DisposableEffect(Unit) {
        onDispose {
            player.release()
        }
    }
}
