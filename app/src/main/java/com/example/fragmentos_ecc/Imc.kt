package com.example.fragmentos_ecc

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [Imc.newInstance] factory method to
 * create an instance of this fragment.
 */
class Imc : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_imc, container, false)

        val peso = view.findViewById<TextView>(R.id.peso)
        val altura = view.findViewById<TextView>(R.id.altura)
        val calcularimc = view.findViewById<Button>(R.id.calcularimc)
        val imcnum = view.findViewById<TextView>(R.id.resultadoimc)

        peso.text = "0.0"
        altura.text = "0.0"

        calcularimc.setOnClickListener {

            val p = peso.text.toString().toDouble()
            val a = altura.text.toString().toDouble()

            if(a!=0.0&&p!=0.0){
                val rimc = p/a
                imcnum.text = rimc.toString()
            }
        }

        return view
    }
}