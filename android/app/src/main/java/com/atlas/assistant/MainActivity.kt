package com.atlas.assistant

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.widget.*
import android.graphics.Color
import android.view.ViewGroup
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private lateinit var output: TextView
    private lateinit var input: EditText
    private lateinit var tts: TextToSpeech
    private var recognizer: SpeechRecognizer? = null
    private val notes = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 20)
            setBackgroundColor(Color.rgb(8, 17, 32))
        }
        val title = TextView(this).apply {
            text = "ATLAS AI"
            textSize = 30f
            setTextColor(Color.rgb(91, 220, 255))
        }
        val subtitle = TextView(this).apply {
            text = "Tu asistente personal · versión inicial"
            textSize = 14f
            setTextColor(Color.LTGRAY)
        }
        output = TextView(this).apply {
            text = "Hola. Soy ATLAS. Puedes escribirme o usar el micrófono."
            textSize = 17f
            setTextColor(Color.WHITE)
            setPadding(0, 22, 0, 22)
        }
        input = EditText(this).apply {
            hint = "Escribe un mensaje..."
            setHintTextColor(Color.GRAY)
            setTextColor(Color.WHITE)
            setSingleLine(false)
            setBackgroundColor(Color.rgb(27, 42, 61))
            setPadding(14, 12, 14, 12)
        }
        val send = Button(this).apply { text = "Enviar"; setOnClickListener { respond(input.text.toString()); input.text.clear() } }
        val speak = Button(this).apply { text = "🎙 Hablar"; setOnClickListener { listen() } }
        val read = Button(this).apply { text = "🔊 Leer respuesta"; setOnClickListener { tts.speak(output.text, TextToSpeech.QUEUE_FLUSH, null, "atlas_reply") } }
        val save = Button(this).apply { text = "Guardar nota"; setOnClickListener {
            val value = input.text.toString().trim()
            if (value.isNotEmpty()) { notes.add(value); output.text = "Nota guardada en este dispositivo."; input.text.clear() }
        } }
        listOf(title, subtitle, output, input, send, speak, read, save).forEach { view ->
            root.addView(view, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { bottomMargin = 10 })
        }
        setContentView(root)
    }

    private fun respond(raw: String) {
        val q = raw.trim()
        if (q.isEmpty()) return
        val lower = q.lowercase(Locale("es", "ES"))
        output.text = when {
            lower.contains("hora") -> "Puedes consultar la hora en la barra superior de tu teléfono."
            lower.contains("nota") -> if (notes.isEmpty()) "Todavía no tienes notas guardadas." else "Tienes ${notes.size} nota(s): " + notes.joinToString(" · ")
            lower.contains("quién eres") || lower.contains("quien eres") -> "Soy ATLAS AI, tu asistente personal para Android."
            lower.contains("hola") -> "¡Hola! ¿En qué puedo ayudarte?"
            else -> "Te escuché: «$q». Esta versión inicial funciona sin API de pago. La conexión con un motor de inteligencia artificial se añadirá en la siguiente etapa."
        }
    }

    private fun listen() {
        if (!SpeechRecognizer.isRecognitionAvailable(this)) {
            output.text = "El reconocimiento de voz no está disponible en este dispositivo."
            return
        }
        recognizer?.destroy()
        recognizer = SpeechRecognizer.createSpeechRecognizer(this)
        recognizer?.setRecognitionListener(object : android.speech.RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) { output.text = "Te escucho..." }
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onError(error: Int) { output.text = "No pude reconocer la voz. Inténtalo otra vez." }
            override fun onResults(results: Bundle?) {
                val text = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull().orEmpty()
                respond(text)
            }
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es-EC")
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Habla con ATLAS")
        }
        recognizer?.startListening(intent)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) tts.language = Locale("es", "EC")
    }
    override fun onDestroy() {
        recognizer?.destroy()
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}
