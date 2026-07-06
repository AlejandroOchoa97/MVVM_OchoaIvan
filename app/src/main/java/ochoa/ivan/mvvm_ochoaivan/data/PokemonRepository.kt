package ochoa.ivan.mvvm_ochoaivan.data

import ochoa.ivan.mvvm_ochoaivan.data.models.Pokemon


class PokemonRepository {

    private val pokemons = mutableListOf<Pokemon>()

    fun addPokemon(pokemon: Pokemon){
        pokemons.add(pokemon)
    }

    fun getPokemons(): List<Pokemon> = pokemons.toList()


}