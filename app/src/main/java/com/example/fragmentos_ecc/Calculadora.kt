package com.example.fragmentos_ecc

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [Calculadora.newInstance] factory method to
 * create an instance of this fragment.
 */
class Calculadora : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_calculadora, container, false)

        val primer_n = view.findViewById<TextView>(R.id.primer_n)
        val segundo_n = view.findViewById<TextView>(R.id.segundo_n)
        val operacion = view.findViewById<TextView>(R.id.operacion)
        val calcular = view.findViewById<Button>(R.id.btmigual)
        val borrar = view.findViewById<Button>(R.id.btmborr)
        val resultado = view.findViewById<TextView>(R.id.resultado)

        var sig = false

        val numeros = listOf(
            R.id.btm0, R.id.btm1, R.id.btm2, R.id.btm3, R.id.btm4,
            R.id.btm5, R.id.btm6, R.id.btm7, R.id.btm8, R.id.btm9
        )

        val operaciones = listOf(
            R.id.btmsum, R.id.btmrest, R.id.btmdiv, R.id.btmmult
        )

        for (id in numeros) {
            view.findViewById<Button>(id).setOnClickListener { v ->
                val numero = (v as Button).text.toString()

                if (!sig) {
                    primer_n.text = primer_n.text.toString() + numero
                } else {
                    segundo_n.text = segundo_n.text.toString() + numero
                }
            }
        }

        for (id in operaciones) {
            view.findViewById<Button>(id).setOnClickListener { v ->

                val nuevaOp = (v as Button).text.toString()

                if (primer_n.text.isEmpty() && resultado.text.isNotEmpty()) {
                    primer_n.text = resultado.text
                    resultado.text = ""
                }

                if (segundo_n.text.isNotEmpty()) {

                    val n1 = primer_n.text.toString().toDouble()
                    val n2 = segundo_n.text.toString().toDouble()
                    val op = operacion.text.toString()

                    val cal = when (op) {
                        "+" -> n1 + n2
                        "-" -> n1 - n2
                        "x" -> n1 * n2
                        "/" -> n1 / n2
                        else -> 0.0
                    }

                    primer_n.text = cal.toString()
                    segundo_n.text = ""
                }

                operacion.text = nuevaOp
                sig = true
            }
        }

        // Botón igual
        calcular.setOnClickListener {

            if (primer_n.text.isEmpty() || segundo_n.text.isEmpty()) return@setOnClickListener

            val n1 = primer_n.text.toString().toDouble()
            val n2 = segundo_n.text.toString().toDouble()
            val op = operacion.text.toString()

            val cal = when (op) {
                "+" -> n1 + n2
                "-" -> n1 - n2
                "x" -> n1 * n2
                "/" -> n1 / n2
                else -> 0.0
            }

            primer_n.text = ""
            segundo_n.text = ""
            operacion.text = ""

            resultado.text = cal.toString()
            sig = false
        }

        // Botón borrar
        borrar.setOnClickListener {
            primer_n.text = ""
            segundo_n.text = ""
            operacion.text = ""
            resultado.text = ""
            sig = false
        }

        return view
    }
}