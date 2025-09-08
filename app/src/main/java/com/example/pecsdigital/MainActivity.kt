package com.example.pecsdigital

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.*

class MainActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var recyclerView: RecyclerView
    private lateinit var spinner: Spinner
    private lateinit var tts: TextToSpeech
    private lateinit var adapter: PecsAdapter

    private val items = mutableListOf(
        PecsItem("Água", R.drawable.ic_agua, "Água"),
        PecsItem("Comida", R.drawable.ic_comida, "Comida"),
        PecsItem("Brinquedo", R.drawable.ic_brinquedo, "Brinquedo"),
        PecsItem("Dor de barriga", R.drawable.ic_dor_barriga, "Estou com dor de barriga"),
        PecsItem("Fazer xixi", R.drawable.ic_xixi, "Quero fazer xixi"),
        PecsItem("Fazer cocô", R.drawable.ic_coco, "Quero fazer cocô"),
        PecsItem("Assistir TV", R.drawable.ic_tv, "Quero assistir televisão"),
        PecsItem("Suco de laranja", R.drawable.ic_suco, "Quero suco de laranja"),
        PecsItem("Banana", R.drawable.ic_banana, "Quero comer banana"),
        PecsItem("Ligar para ajuda", R.drawable.ic_ajuda, "Preciso de ajuda"),
        PecsItem("Chamar família", R.drawable.ic_familia, "Quero falar com a minha família"),
        PecsItem("Estou com dor", R.drawable.ic_dor, "Estou com dor")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tts = TextToSpeech(this, this)

        recyclerView = findViewById(R.id.recyclerView)
        spinner = findViewById(R.id.spinnerMode)

        adapter = PecsAdapter(items) { speak(it.ttsText) }
        recyclerView.adapter = adapter
        setGridMode()

        // Spinner
        ArrayAdapter.createFromResource(
            this,
            R.array.modes,
            android.R.layout.simple_spinner_item
        ).also { arrayAdapter ->
            arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinner.adapter = arrayAdapter
        }

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position == 0) setGridMode() else setListMode()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setGridMode() {
        recyclerView.layoutManager = GridLayoutManager(this, 3)
        adapter.mode = PecsAdapter.Mode.GRID
        adapter.notifyDataSetChanged()
    }

    private fun setListMode() {
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter.mode = PecsAdapter.Mode.LIST
        adapter.notifyDataSetChanged()
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale("pt", "BR")
            tts.setSpeechRate(1.0f)
        }
    }

    private fun speak(text: String) {
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "pecs_tts")
    }

    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
}
