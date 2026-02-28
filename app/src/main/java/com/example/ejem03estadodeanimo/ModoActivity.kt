package com.example.ejem03estadodeanimo

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class ModoActivity: AppCompatActivity(){
    private val viewModel: MoodViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mood)

        val tvEmoji = findViewById<TextView>(R.id.atvEmoji)
        val layout = findViewById<LinearLayout>(R.id.layoutPrincipal)

        //observamos el texto
        viewModel.emoji.observe(this){emoji -> tvEmoji.text = emoji}

        //observemos el color
        viewModel.color.observe(this){color ->
            layout.setBackgroundColor(android.graphics.Color.parseColor(color))
        }

        findViewById<Button>(R.id.btnFeliz).setOnClickListener {
            viewModel.cambiarModo(true) }
        findViewById<Button>(R.id.btnEnojado).setOnClickListener {
            viewModel.cambiarModo(false)
        }
    }
}































