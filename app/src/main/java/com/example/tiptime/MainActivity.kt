package com.example.tiptime

import android.graphics.Typeface
import android.os.Bundle
import android.os.PersistableBundle
import android.view.LayoutInflater
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tiptime.databinding.ActivityMainBinding
import com.google.android.material.snackbar.BaseTransientBottomBar
import com.google.android.material.snackbar.Snackbar

import kotlin.math.floor
import kotlin.text.clear

class MainActivity : AppCompatActivity() {
     var total = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        total = savedInstanceState?.getDouble("total") ?: 0.0
        binding.resultTv.text = total.toString()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        binding.calBtn.setOnClickListener {
            val cost = binding.serviceEt.text.toString().toDouble()
            val checkedRB = binding.group.checkedRadioButtonId
            val tip = when(checkedRB){
                R.id.amazing_rb -> 0.2
                R.id.good_rb -> 0.18
                else -> 0.15
            }

            total = cost * tip
            if (binding.roundTipSwitch.isChecked)
                total =  floor(total)


            binding.resultTv.text = "$$total"



            Snackbar.make(binding.root,"reset", BaseTransientBottomBar.LENGTH_INDEFINITE)
                .setAction("Proceed"){
                    binding.serviceEt.text?.clear()
                    binding.group.check(R.id.amazing_rb)
                    binding.resultTv.text = "Tip Stohy amount"
                    binding.roundTipSwitch.isChecked = true
                }

                .show()

        }
    }



    override fun onSaveInstanceState(outState: Bundle, outPersistentState: PersistableBundle) {
        super.onSaveInstanceState(outState, outPersistentState)
        outState.putDouble("total" , total)
    }

}