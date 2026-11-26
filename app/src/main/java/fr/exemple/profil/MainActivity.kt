package fr.exemple.profil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.material3.lightColorScheme

private val couleursProfil = lightColorScheme(
    primary = Color(0xFF235D50),
    onPrimary = Color.White,
    background = Color(0xFFE9F2EE),
    surface = Color(0xFFFFFDF8),
    onSurface = Color(0xFF172C25)
)

private data class Profil(
    val nom: String,
    val role: String,
    val description: String,
    val competences: List<String>,
    val disponibilite: String,
    val action: String
)

private val profilAndroid = Profil(
    nom = "Camille Laurent",
    role = "Développeuse Android junior",
    description = "Je crée des applications mobiles accessibles et faciles à prendre en main.",
    competences = listOf("Kotlin", "Jetpack Compose", "Git"),
    disponibilite = "Disponible pour un stage à Lyon",
    action = "Contacter Camille"
)

private val profilWeb = Profil(
    nom = "Malik Bernard",
    role = "Développeur full-stack",
    description = "Je transforme des besoins métier en outils web simples à utiliser.",
    competences = listOf("TypeScript", "Node.js", "PostgreSQL"),
    disponibilite = "Disponible pour une mission à distance",
    action = "Voir le portfolio de Malik"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = couleursProfil) {
                EcranProfil(profil = profilAndroid, onAction = {
                    // L'action pourra être reliée à un moyen de contact.
                })
            }
        }
    }
}

@Composable
private fun EcranProfil(
    profil: Profil,
    onAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        FicheProfil(
            profil = profil,
            onAction = onAction,
            modifier = Modifier
                .padding(innerPadding)
                .padding(20.dp)
                .fillMaxWidth()
        )
    }
}

@Composable
private fun FicheProfil(
    profil: Profil,
    onAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier, shape = MaterialTheme.shapes.extraLarge) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            EnteteProfil(profil.nom, profil.role)
            Text(profil.description, style = MaterialTheme.typography.bodyLarge)
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Compétences", style = MaterialTheme.typography.titleMedium)
                profil.competences.forEach { competence ->
                    LigneCompetence(competence)
                }
            }
            InformationProfil("Disponibilité", profil.disponibilite)
            ActionProfil(profil.action, onAction)
        }
    }
}

@Composable
private fun EnteteProfil(nom: String, role: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(nom, style = MaterialTheme.typography.headlineMedium)
        Text(role, color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
private fun LigneCompetence(competence: String, modifier: Modifier = Modifier) {
    Text("•  $competence", modifier = modifier, style = MaterialTheme.typography.bodyMedium)
}

@Composable
private fun InformationProfil(titre: String, valeur: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(titre, style = MaterialTheme.typography.titleMedium)
        Text(valeur, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun ActionProfil(libelle: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.primary
    ) {
        Text(
            text = libelle,
            modifier = Modifier
                .clickable(role = Role.Button, onClick = onClick)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Preview(name = "Android junior", widthDp = 390, heightDp = 620, showBackground = true)
@Composable
private fun ApercuAndroid() {
    MaterialTheme(colorScheme = couleursProfil) {
        EcranProfil(profil = profilAndroid, onAction = {})
    }
}

@Preview(name = "Full-stack", widthDp = 390, heightDp = 620, showBackground = true)
@Composable
private fun ApercuWeb() {
    MaterialTheme(colorScheme = couleursProfil) {
        EcranProfil(profil = profilWeb, onAction = {})
    }
}
