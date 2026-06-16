package gomez.josue.composepokedex.domain

data class Pokemon(
var nombre: String,
var numero: Int,
var tipo: String,
var descripcion: String,
var peso: Float,
var altura: Float,
var favorito: Boolean,
var habilidad: String,
var imagen: Int
)

