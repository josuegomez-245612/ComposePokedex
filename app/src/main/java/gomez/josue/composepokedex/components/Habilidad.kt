package gomez.josue.composepokedex.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun Habilidad(tipo:String, etiqueta:String, valor:String){
    if(tipo == "Row"){
        Row{
           Etiqueta(etiqueta)
           Text(valor)
        }
    }else{
        Column{
            Etiqueta(etiqueta)
            Text(valor)
        }
    }
}

@Composable
fun Etiqueta(texto:String){
    Text(texto,color = Color.Red)
}