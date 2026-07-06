package ochoa.ivan.mvvm_ochoaivan.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import ochoa.ivan.mvvm_ochoaivan.ui.theme.MVVM_OchoaIvanTheme
import ochoa.ivan.mvvm_ochoaivan.viewmodel.PokemonViewModel

@Composable
fun RegisterPokemonScreen(
    modifier: Modifier = Modifier,
    vm: PokemonViewModel = viewModel()
) {
    val number by vm.number.collectAsState()
    val name by vm.name.collectAsState()
    val type by vm.type.collectAsState()
    val description by vm.description.collectAsState()
    val pokemons by vm.pokemons.collectAsState()
    val message by vm.message.collectAsState()

    RegisterPokemonContent(
        number = number,
        name = name,
        type = type,
        description = description,
        pokemonsCount = pokemons.size,
        message = message,
        onNumberChange = vm::onNumberChange,
        onNameChange = vm::onNameChange,
        onTypeChange = vm::onTypeChange,
        onDescriptionChange = vm::onDescriptionChange,
        onRegisterClick = vm::registerPokemon,
        modifier = modifier
    )
}

@Composable
fun RegisterPokemonContent(
    number: String,
    name: String,
    type: String,
    description: String,
    pokemonsCount: Int,
    message: String?,
    onNumberChange: (String) -> Unit,
    onNameChange: (String) -> Unit,
    onTypeChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onRegisterClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(text = "Registrar Pokémon")
        OutlinedTextField(
            value = number,
            onValueChange = onNumberChange,
            label = { Text("Número") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = name,
            onValueChange = onNameChange,
            label = { Text("Nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = type,
            onValueChange = onTypeChange,
            label = { Text("Tipo") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = description,
            onValueChange = onDescriptionChange,
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = onRegisterClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar")
        }
        Text("Pokémon registrados: $pokemonsCount")
        message?.let { Text(it) }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterPokemonScreenPreview() {
    MVVM_OchoaIvanTheme {
        RegisterPokemonContent(
            number = "25",
            name = "Pikachu",
            type = "Eléctrico",
            description = "Pokémon ratón",
            pokemonsCount = 5,
            message = "Pokémon registrado con éxito",
            onNumberChange = {},
            onNameChange = {},
            onTypeChange = {},
            onDescriptionChange = {},
            onRegisterClick = {}
        )
    }
}
