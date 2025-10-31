package com.example.myapplication

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import com.example.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding : ActivityMainBinding;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonCalculate.setOnClickListener(this)
    }

    override fun onClick(view: View) {
        if (view.id == R.id.buttonCalculate){
            val salario = binding.editTextSalary.text.toString().toFloat()
            val gastos = binding.editTextGastos.text.toString().toFloat()
            val dependentes = binding.editTextDependentes.text.toString().toInt()

            if(salario <= 0.0){
                Toast.makeText(applicationContext,R.string.valid_value, Toast.LENGTH_SHORT).show()

            }else {

                val deducao_dep = dependentes * 189.59
                val aliquota =
                    if (salario <= 2428.80) {
                        0.0
                    } else if (salario <= 2826.65) {
                        7.5
                    } else if (salario <= 3751.05) {
                        15.0
                    } else if (salario <= 4664.68) {
                        22.5
                    } else {
                        27.5
                    }

                val deducao =
                    if (salario <= 2428.80) {
                        0.0
                    } else if (salario <= 2826.65) {
                        182.16
                    } else if (salario <= 3751.05) {
                        394.16
                    } else if (salario <= 4664.68) {
                        675.49
                    } else {
                        908.73
                    }

                val base = salario - deducao_dep - gastos
                val ir = base * aliquota / 100 - deducao

                binding.textViewValorImposto.text = "R$ ${String.format("%.2f", ir)}"
            }
        }
    }
}
