package br.edu.ifsp.scl.ads.prdm.sc302072x.havagas

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.ifsp.scl.ads.prdm.sc302072x.havagas.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val activityMainBinding: ActivityMainBinding by lazy{
        ActivityMainBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(activityMainBinding.root)
        activityMainBinding.celularCb.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                activityMainBinding.celularLl.visibility = View.VISIBLE
            } else {
                activityMainBinding.celularLl.visibility = View.GONE
            }

        }
        activityMainBinding.formacaoSp.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val formacaoSpinner = resources.getStringArray(R.array.formacao_array)[position]
                    if (formacaoSpinner.equals("Fundamento")) {
                        activityMainBinding.formacaoFundamentalLl.visibility = View.VISIBLE
                    } else if (formacaoSpinner.equals("Medio")) {
                        activityMainBinding.formacaoMedioLl.visibility = View.VISIBLE
                    } else if (formacaoSpinner.equals("Graduacao")) {
                        activityMainBinding.formacaoFundamentalLl.visibility = View.VISIBLE
                    } else if (formacaoSpinner.equals("Especializacao")) {
                        activityMainBinding.formacaoEspecializacaoLl.visibility = View.VISIBLE
                    } else if (formacaoSpinner.equals("Mestrado")) {
                        activityMainBinding.formacaoEspecializacaoLl.visibility = View.VISIBLE
                    } else if (formacaoSpinner.equals("Doutorado")) {
                        activityMainBinding.formacaoEspecializacaoLl.visibility = View.VISIBLE
                    }


                }

                override fun onNothingSelected(parent: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }
            }
    }
    }