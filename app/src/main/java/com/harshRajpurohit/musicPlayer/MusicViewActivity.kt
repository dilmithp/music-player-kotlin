package com.harshRajpurohit.musicPlayer

import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.concurrent.TimeUnit

class MusicViewActivity : AppCompatActivity() {

    // UI Components
    private lateinit var btnBack: ImageButton
    private lateinit var ivAlbumArt: ImageView
    private lateinit var tvSongTitle: TextView
    private lateinit var tvArtistName: TextView
    private lateinit var seekBarProgress: SeekBar
    private lateinit var tvCurrentTime: TextView
    private lateinit var tvTotalTime: TextView
    private lateinit var btnPrevious: ImageButton
    private lateinit var btnPlayPause: ImageButton
    private lateinit var btnNext: ImageButton
    private lateinit var btnShuffle: ImageButton
    private lateinit var btnRepeat: ImageButton
    private lateinit var seekBarVolume: SeekBar

    // MediaPlayer instance
    private var mediaPlayer: MediaPlayer? = null

    // Handler for updating UI
    private val handler = Handler(Looper.getMainLooper())
    private var isPlaying = false

    // Runnable for updating seekbar
    private val updateSeekBar = object : Runnable {
        override fun run() {
            mediaPlayer?.let { mp ->
                if (mp.isPlaying) {
                    val currentPosition = mp.currentPosition
                    seekBarProgress.progress = currentPosition
                    tvCurrentTime.text = formatTime(currentPosition)
                    handler.postDelayed(this, 1000)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.music_view)

        initializeViews()
        setupClickListeners()
        setupSeekBars()
    }

    private fun initializeViews() {
        btnBack = findViewById(R.id.btnBack)
        ivAlbumArt = findViewById(R.id.ivAlbumArt)
        tvSongTitle = findViewById(R.id.tvSongTitle)
        tvArtistName = findViewById(R.id.tvArtistName)
        seekBarProgress = findViewById(R.id.seekBarProgress)
        tvCurrentTime = findViewById(R.id.tvCurrentTime)
        tvTotalTime = findViewById(R.id.tvTotalTime)
        btnPrevious = findViewById(R.id.btnPrevious)
        btnPlayPause = findViewById(R.id.btnPlayPause)
        btnNext = findViewById(R.id.btnNext)
        btnShuffle = findViewById(R.id.btnShuffle)
        btnRepeat = findViewById(R.id.btnRepeat)
        seekBarVolume = findViewById(R.id.seekBarVolume)
    }

    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish() // Close this activity and go back
        }

        btnPlayPause.setOnClickListener {
            togglePlayPause()
        }

        btnNext.setOnClickListener {
            playNextSong()
        }

        btnPrevious.setOnClickListener {
            playPreviousSong()
        }

        btnShuffle.setOnClickListener {
            toggleShuffle()
        }

        btnRepeat.setOnClickListener {
            toggleRepeat()
        }
    }

    private fun setupSeekBars() {
        // Progress SeekBar
        seekBarProgress.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    mediaPlayer?.seekTo(progress)
                    tvCurrentTime.text = formatTime(progress)
                }
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Volume SeekBar
        seekBarVolume.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    val volume = progress / 100.0f
                    mediaPlayer?.setVolume(volume, volume)
                }
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun togglePlayPause() {
        mediaPlayer?.let { mp ->
            if (mp.isPlaying) {
                mp.pause()
                btnPlayPause.setImageResource(R.drawable.play_icon)
                isPlaying = false
                handler.removeCallbacks(updateSeekBar)
            } else {
                mp.start()
                btnPlayPause.setImageResource(R.drawable.pause_icon)
                isPlaying = true
                handler.post(updateSeekBar)
            }
        }
    }

    private fun playNextSong() {
        // Implement next song logic
        // This would typically involve getting the next song from a playlist
        // For now, just show a placeholder
    }

    private fun playPreviousSong() {
        // Implement previous song logic
        // This would typically involve getting the previous song from a playlist
        // For now, just show a placeholder
    }

    private fun toggleShuffle() {
        // Implement shuffle toggle logic
        // You can change the button appearance to show shuffle state
    }

    private fun toggleRepeat() {
        // Implement repeat toggle logic
        // You can change the button appearance to show repeat state
    }

    private fun initializeMediaPlayer(songPath: String) {
        try {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer().apply {
                setDataSource(songPath)
                prepare()

                setOnPreparedListener { mp ->
                    seekBarProgress.max = mp.duration
                    tvTotalTime.text = formatTime(mp.duration)
                    tvCurrentTime.text = "0:00"
                }

                setOnCompletionListener {
                    // Auto play next song when current song completes
                    playNextSong()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun formatTime(milliseconds: Int): String {
        val minutes = TimeUnit.MILLISECONDS.toMinutes(milliseconds.toLong())
        val seconds = TimeUnit.MILLISECONDS.toSeconds(milliseconds.toLong()) % 60
        return String.format("%d:%02d", minutes, seconds)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(updateSeekBar)
        mediaPlayer?.release()
        mediaPlayer = null
    }

    override fun onPause() {
        super.onPause()
        // Optionally pause music when activity is paused
        // mediaPlayer?.pause()
    }

    override fun onResume() {
        super.onResume()
        // Resume music if it was playing
        if (isPlaying) {
            handler.post(updateSeekBar)
        }
    }
}
