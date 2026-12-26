package com.example.appkotlin

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        variablesYConstantes()
    }

    /*
     Aqui vamos a hablar
     de variables y constantes
    */
    private fun variablesYConstantes() {
        // Esto es una parte de variables
        var myFirstVariable = "Hello Hackerman!"
        var myFirstNumber = 1
        println(myFirstVariable)

        // Las variables pueden cambiar
        myFirstVariable = "Bienvenidos a MoureDev"
        println(myFirstVariable)

        //No se puede cambiar el tipo de dato que se a decidido
        // en un principio para esa variable
        // myFirstVariable = 1

        var mySecondVariable = "Suscribete"
        println(mySecondVariable)

        // Se puede asignar el valor de otras variables
        mySecondVariable = myFirstVariable
        // Toma el ultimo valor asignado a myFirstVariable
        println(mySecondVariable)

        myFirstVariable = "¿Ya te has suscrito?"
        println(myFirstVariable)

        // CONSTANTES
        val myFirstConstant = "¿Te ha gustado el tutorial?"
        println(myFirstConstant)

        // Una coonstante tiene un unico valor
        // Por lo que no se puede modificar su valor
        // myFirstConstant = "Si te ha gustado dale a like"

        val mySecondConstant = myFirstVariable
        println(mySecondConstant)
    }

}