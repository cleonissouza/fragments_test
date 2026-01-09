package com.example.fragmenttest

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.bundleOf
import com.example.fragmenttest.fragments.ChamadasFragments
import com.example.fragmenttest.fragments.ConversasFragment

class MainActivity : AppCompatActivity() {

    private lateinit var btnMercado: Button
    private lateinit var btnChamadas: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnMercado = findViewById(R.id.btn_mercado)
        btnChamadas = findViewById(R.id.btn_chamadas)

      /*  val fragmentManager = supportFragmentManager.beginTransaction()
        fragmentManager.add(R.id.fragment_conteudo, ConversasFragment())
        fragmentManager.commit()  ou*/

        //Both codes works


        btnMercado.setOnClickListener {
            val conversasFragment = ConversasFragment()

            val bundle = bundleOf(
                "categoria" to "mercado",
                "usuario" to "cleo"
            )

            conversasFragment.arguments = bundle

            supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragment_conteudo, conversasFragment)
                .commit()
        }

        btnChamadas.setOnClickListener {
            supportFragmentManager
                .beginTransaction()
                .replace(R.id.fragment_conteudo, ChamadasFragments())
                .commit()
        }

    }
}