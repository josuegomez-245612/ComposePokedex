package gomez.josue.composepokedex

import gomez.josue.composepokedex.components.Chip
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import gomez.josue.composepokedex.components.Habilidad
import gomez.josue.composepokedex.components.PokemonNavigation
import gomez.josue.composepokedex.domain.Pokemon
import gomez.josue.composepokedex.ui.theme.ComposePokedexTheme
class MainActivity : ComponentActivity() {

    val pikachu = Pokemon(
        "Pikachu",
        25,
        "eletrico",
        "Pikachu almacena electricidad en las bolsas de sus mejillas. Puede descargar electricidad para defenderse o ayudar a otros Pikachu débiles. Habita en bosques donde vive en grupos y sus descargas acumuladas pueden causar tormentas eléctricas.",
        6F,
        0.4F,
        true,
        "Bomba Rayo",
        R.drawable.pikachu
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposePokedexTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        pokemon = pikachu,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun PokemonHeader(name:String, number:Int, fav:Boolean){
    Row(Modifier.fillMaxWidth().padding(15.dp),
        horizontalArrangement = Arrangement.SpaceBetween){
        Column{
            Text(name)
            Text("${number}",
                modifier = Modifier.align(Alignment.End))

        }
        Box(){
            Image(
                painter = painterResource(R.drawable.pokeball),
                contentDescription = "Pokeball image",
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(130.dp)
                    .offset(30.dp,45.dp)
            )
            Image(
                painter = painterResource(if(fav)R.drawable.star_filled else R.drawable.star_outline),
                contentDescription =if(fav) "Yellow star filled" else "yellow star outlined",
                modifier = Modifier.size(20.dp)
                    .offset(115.dp,0.dp)
            )
        }

    }
}
@Composable
fun Greeting(pokemon: Pokemon, modifier: Modifier = Modifier) {
    Column(
        Modifier
            .background(Color(0xFFE3350D), RectangleShape)
            .fillMaxSize()
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            PokemonNavigation(
                position = "left",
                image = R.drawable.pikachu,
                name = "Arbok",
                number = 24
            )
            PokemonNavigation(
                position = "right",
                image = R.drawable.pikachu,
                name = "Raichu",
                number = 26
            )
        }
        PokemonHeader(pokemon.nombre, pokemon.numero, pokemon.favorito)
        PokemonCard(
            pokemon.nombre,
            pokemon.numero,
            pokemon.descripcion,
            pokemon.tipo,
            pokemon.peso,
            pokemon.altura,
            pokemon.habilidad,
            pokemon.imagen
        )
    }
}
@Composable
fun PokemonCard(name:String, number:Int,descripcion:String,tipo:String, peso:Float,altura:Float,habilidad:String,image:Int){
Box(contentAlignment = Alignment.TopCenter){
    Image(painter = painterResource(image),
        contentDescription = name,
        Modifier.offset(0.dp, -80.dp)
            .zIndex(2f)
            .size(130.dp)
    )
    Card(Modifier.fillMaxWidth().fillMaxHeight(),
    elevation = CardDefaults.cardElevation(defaultElevation = 15.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)){
        Column(Modifier.fillMaxWidth()){
            Chip(tipo,Color.Yellow,
                Modifier.padding(top = 15.dp).align(Alignment.CenterHorizontally)
                )
            Row(Modifier.fillMaxWidth().align(Alignment.CenterHorizontally).padding(top = 15.dp),horizontalArrangement = Arrangement.SpaceEvenly){
Column{
    Habilidad("Row","Altura","${altura}")
    Habilidad("Row","Peso","${peso}")
}
                Habilidad("Column","Habilidad",habilidad)
            }
            Row(Modifier.fillMaxWidth()
                .align(Alignment.CenterHorizontally)
                .padding(top = 25.dp)){
                Text(descripcion)

            }
        }
    }
}
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposePokedexTheme {
        Greeting( Pokemon(
            "Pikachu",
            25,
            "eletrico",
            "pokemon de tipo electrico, lanza rayos por sus mejillas",
            6F,
            0.4F,
            true,
            "Bomba Rayo",
            R.drawable.pikachu
        ))
    }
}
@Preview(showBackground = true)
@Composable
fun PokemonHeaderPreview(){
    ComposePokedexTheme {
        PokemonHeader("Pikachu",25,true)
    }
}
