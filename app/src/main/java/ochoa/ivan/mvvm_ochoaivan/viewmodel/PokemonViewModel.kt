package ochoa.ivan.mvvm_ochoaivan.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import ochoa.ivan.mvvm_ochoaivan.data.PokemonRepository
import ochoa.ivan.mvvm_ochoaivan.data.models.Pokemon

class PokemonViewModel : ViewModel() {
    private val repository = PokemonRepository()

    private val _pokemons = MutableStateFlow<List<Pokemon>>(emptyList())
    val pokemons: StateFlow<List<Pokemon>> = _pokemons

    private val _number = MutableStateFlow("")
    val number: StateFlow<String> = _number

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name

    private val _type = MutableStateFlow("")
    val type: StateFlow<String> = _type

    private val _description = MutableStateFlow("")
    val description: StateFlow<String> = _description

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    fun onNumberChange(value: String) { _number.value = value }
    fun onNameChange(value: String) { _name.value = value }
    fun onTypeChange(value: String) { _type.value = value }
    fun onDescriptionChange(value: String) { _description.value = value }

    fun registerPokemon() {
        val pokemonNumber = _number.value.toIntOrNull()
        if (pokemonNumber == null || _name.value.isBlank() || _type.value.isBlank()) {
            _message.value = "Completa número, nombre y tipo"
            return
        }

        repository.addPokemon(
            Pokemon(
                number = pokemonNumber,
                name = _name.value.trim(),
                type = _type.value.trim(),
                description = _description.value.trim()
            )
        )
        _pokemons.value = repository.getPokemons()
        _number.value = ""
        _name.value = ""
        _type.value = ""
        _description.value = ""
        _message.value = "Pokémon registrado"
    }
}
