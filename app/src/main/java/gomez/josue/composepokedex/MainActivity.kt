package gomez.josue.composepokedex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import gomez.josue.composepokedex.domain.Pokemon
import gomez.josue.composepokedex.ui.theme.ComposePokedexTheme
class MainActivity : ComponentActivity() {

    val pikachu = Pokemon(
        "Pikachu",
        25,
        "eletrico",
        "pokemon de tipo electrico, lanza rayos por sus mejillas",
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
                        name = "Android",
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
            Text("#${number}",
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
                modifier = Modifier.size(130.dp)
                    .offset(30.dp,45.dp)
            )
        }

    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposePokedexTheme {
        Greeting("Android")
    }
}
@Preview(showBackground = true)
@Composable
fun PokemonHeaderPreview(){
    ComposePokedexTheme {
        PokemonHeader("Pikachu",25,true)
    }
}