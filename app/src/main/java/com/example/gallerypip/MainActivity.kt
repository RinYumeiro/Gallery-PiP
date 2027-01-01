package com.example.gallerypip

import android.app.Activity
import android.app.PictureInPictureParams
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Rational
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var preview: ImageView
    private var selectedImage: Uri? = null

    private val picker = registerForActivityResult(
        androidx.activity.result.contract.ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) showImage(uri)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(18, 18, 18)
        window.navigationBarColor = Color.BLACK

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 28, 20, 20)
            setBackgroundColor(Color.rgb(18, 18, 18))
        }
        val title = TextView(this).apply {
            text = "Gallery PiP"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL
        }
        val subtitle = TextView(this).apply {
            text = "Pilih foto, lalu tampilkan dalam jendela mengambang."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 8, 0, 18)
        }
        preview = ImageView(this).apply {
            setBackgroundColor(Color.rgb(38, 38, 38))
            scaleType = ImageView.ScaleType.FIT_CENTER
            contentDescription = "Pratinjau foto"
        }
        val pickButton = Button(this).apply {
            text = "Pilih Foto"
            setOnClickListener { picker.launch("image/*") }
        }
        val pipButton = Button(this).apply {
            text = "Tampilkan Picture-in-Picture"
            setOnClickListener { enterPhotoPip() }
        }
        root.addView(title)
        root.addView(subtitle)
        root.addView(preview, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ).apply { bottomMargin = 16 })
        root.addView(pickButton)
        root.addView(pipButton)
        setContentView(root)
    }

    private fun showImage(uri: Uri) {
        selectedImage = uri
        preview.setImageURI(uri)
    }

    private fun enterPhotoPip() {
        if (selectedImage == null) {
            Toast.makeText(this, "Pilih foto terlebih dahulu.", Toast.LENGTH_SHORT).show()
            return
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val params = PictureInPictureParams.Builder()
                .setAspectRatio(Rational(16, 9))
                .build()
            enterPictureInPictureMode(params)
        } else {
            Toast.makeText(this, "Picture-in-Picture memerlukan Android 8.0 atau lebih baru.", Toast.LENGTH_LONG).show()
        }
    }
}
