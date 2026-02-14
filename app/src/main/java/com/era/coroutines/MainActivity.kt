package com.era.coroutines

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity(): AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val a = lifecycleScope.launch {
            println("İşlem başladı")
        }

        a.cancel()
        if (a.isCancelled)
            println("İşlem iptal edildi")
        else
            println("İşlem devam ediyor")

       lifecycleScope.launch {
            val def = async { veriGozlemle() }
            val def2 = async { veriGozlemle2() }
            var paralel = "${def.await()} " + def2.await()
            findViewById<TextView>(R.id.textView).text = paralel
            delay(2000) //1 saniye bekle
           paralel = "${def.await()}3 " + def2.await() //Sonucu al
           findViewById<TextView>(R.id.textView).text = paralel
        }


    }
}
suspend fun veriGozlemle(): Int {          //Bu fonksiyonları başka bir class tan ççağırmak mimari açıdan daha mantıklı olur
    delay(2000)
    return 5  // Burada veri çekme işlemi yapılabilir
}

suspend fun veriGozlemle2(): String{
        delay(2000)
        return "Ahmet"
    }