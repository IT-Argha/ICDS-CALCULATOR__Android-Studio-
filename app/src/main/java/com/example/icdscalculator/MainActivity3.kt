package com.example.icdscalculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity3 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)

        val inPow = findViewById<EditText>(R.id.inPow)
        val inSev = findViewById<EditText>(R.id.inSev)
        val inGnl = findViewById<EditText>(R.id.inGnl)

        val ttlBnf = findViewById<TextView>(R.id.TtlBnf)
        val cBtn = findViewById<Button>(R.id.cBtn)
        val resetBtn = findViewById<Button>(R.id.RsetBtn)

        val eggPwo = findViewById<TextView>(R.id.EggPwo)
        val eggSevere = findViewById<TextView>(R.id.EggSevere)
        val eggGne = findViewById<TextView>(R.id.EggGne)
        val eggTotal = findViewById<TextView>(R.id.EggTotal)

        val vegPwo = findViewById<TextView>(R.id.vegPwo)
        val vgeSevere = findViewById<TextView>(R.id.vgeSevere)
        val vgeGne = findViewById<TextView>(R.id.vgeGne)
        val vegTotal = findViewById<TextView>(R.id.vegTotal)
        val eggVegSoaTtl = findViewById<TextView>(R.id.EggVegSoaTtl)
        val allTtlcost = findViewById<TextView>(R.id.AllTtlcost)

        val genMngSlsk = findViewById<TextView>(R.id.GenMngSlsk)
        val severeMngSlsk = findViewById<TextView>(R.id.SevereMngSlsk)
        val ctatuSugGenCost = findViewById<TextView>(R.id.CtatuSugGenCost)
        val chatuSugSevereCost = findViewById<TextView>(R.id.ChatuSugSevereCost)
        val chatuSugTtlcost = findViewById<TextView>(R.id.ChatuSugTtlcost)

        cBtn.setOnClickListener {
            val powL = inPow.text.toString().toIntOrNull() ?: 0
            val sev = inSev.text.toString().toIntOrNull() ?: 0
            val gen = inGnl.text.toString().toIntOrNull() ?: 0

            ttlBnf.text = (powL + sev + gen).toString()

            val egPow = powL * 6.50
            val egSev = sev * 0.0
            val egGen = gen * 0.0
            val egTotalValue = egPow + egSev + egGen
            eggPwo.text = egPow.toMoney()
            eggSevere.text = egSev.toMoney()
            eggGne.text = egGen.toMoney()
            eggTotal.text = egTotalValue.toMoney()

            val vegPw = powL * 1.63
            val vgeSever = sev * 1.09
            val vgeGn = gen * 1.09
            val vegTot = vegPw + vgeSever + vgeGn
            vegPwo.text = vegPw.toMoney()
            vgeSevere.text = vgeSever.toMoney()
            vgeGne.text = vgeGn.toMoney()
            vegTotal.text = vegTot.toMoney()

            val eggVegSoaTt = vegTot + egTotalValue
            eggVegSoaTtl.text = eggVegSoaTt.toMoney()

            val genMngSls = gen
            val severeMngSls = sev
            genMngSlsk.text = genMngSls.toString()
            severeMngSlsk.text = severeMngSls.toString()

            val ctatuSugGenCos = genMngSls * 3.25
            val chatuSugSevereCos = severeMngSls * 3.25
            val chatuSugTtlcos = ctatuSugGenCos + chatuSugSevereCos
            ctatuSugGenCost.text = ctatuSugGenCos.toMoney()
            chatuSugSevereCost.text = chatuSugSevereCos.toMoney()
            chatuSugTtlcost.text = chatuSugTtlcos.toMoney()

            allTtlcost.text = (vegTot + egTotalValue + chatuSugTtlcos).toMoney()
        }

        resetBtn.setOnClickListener {
            listOf(
                inPow,
                inGnl,
                inSev,
                ttlBnf,
                eggPwo,
                eggSevere,
                eggGne,
                eggTotal,
                vegPwo,
                vgeSevere,
                vgeGne,
                vegTotal,
                eggVegSoaTtl,
                genMngSlsk,
                severeMngSlsk,
                ctatuSugGenCost,
                chatuSugSevereCost,
                chatuSugTtlcost,
                allTtlcost
            ).forEach { it.text = "" }
        }
    }

    private fun Double.toMoney(): String = String.format(Locale.US, "%.2f", this)
}
