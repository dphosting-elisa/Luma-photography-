package com.example.gallery

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts

// Basic photo gallery test - pick photos, show them in a grid.
// No editing, no auto, no network, no permissions beyond the Photo Picker.
class GalleryActivity : ComponentActivity() {
    private lateinit var grid: GridLayout

    private val pickPhotos = registerForActivityResult(
        ActivityResultContracts.GetMultipleContents()
    ) { uris: List<Uri> ->
        grid.removeAllViews()
        for (uri in uris) {
            val view = ImageView(this)
            view.setImageURI(uri)
            view.scaleType = ImageView.ScaleType.CENTER_CROP
            val size = 300
            view.layoutParams = GridLayout.LayoutParams().apply {
                width = size
                height = size
            }
            grid.addView(view)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        grid = GridLayout(this)
        grid.columnCount = 3
        val pickButton = Button(this)
        pickButton.text = "Pick photos"
        pickButton.setOnClickListener { pickPhotos.launch("image/*") }
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.addView(pickButton)
        layout.addView(grid)
        setContentView(layout)
    }
}
