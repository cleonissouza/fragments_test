package com.example.fragmenttest.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.fragmenttest.R

/*class ConversasFragment : Fragment(R.layout.fragment_conversas) {*/
class ConversasFragment : Fragment() {

    private lateinit var btnExecutar: Button
    private lateinit var tvNome: TextView
    private lateinit var tvCategoria: TextView
    private lateinit var edtNome: EditText

    private var categoria: String? = null
    private var usuario: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        categoria = arguments?.getString("categoria")
        usuario = arguments?.getString("usuario")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(
                R.layout.fragment_conversas,
                container, false
        )

        btnExecutar = view.findViewById(R.id.btn_executar)
        tvNome = view.findViewById(R.id.tvNome)
        tvCategoria = view.findViewById(R.id.tv_categoria)
        edtNome = view.findViewById(R.id.edtNome)

        tvCategoria.text = categoria
        tvNome.text = usuario

        btnExecutar.setOnClickListener {
            val nome = edtNome.text.toString()
            tvNome.text = nome
        }

        return view
    }
}