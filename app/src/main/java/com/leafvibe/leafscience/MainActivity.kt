package com.leafvibe.leafscience

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SubjectHome() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SubjectHome() {
    val accent = Color(0xFF7C9B26)
    val topics = listOf("Matière et énergie", "Forces et mouvements", "Électricité", "Chimie", "Méthode scientifique")
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<String?>(null) }
    var tab by remember { mutableStateOf("Bibliothèque") }
    val filtered = topics.filter { it.contains(query, ignoreCase = true) }
    MaterialTheme(colorScheme = lightColorScheme(primary = accent)) {
        Scaffold(topBar = { TopAppBar(title = { Text("LeafScience") }) }) { padding ->
            LazyColumn(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                item {
                    Text("Sciences — apprendre, comprendre et progresser", style = MaterialTheme.typography.titleLarge)
                    Text("Bibliothèque organisée, fiches, révisions et suivi personnel. Contenus enregistrés localement.")
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Bibliothèque", "Fiches", "Quiz", "Progression").forEach { label ->
                            FilterChip(selected = tab == label, onClick = { tab = label }, label = { Text(label) })
                        }
                    }
                }
                item { OutlinedTextField(query, { query = it }, Modifier.fillMaxWidth(), label = { Text("Rechercher en sciences") }, singleLine = true) }
                item { Text(if (tab == "Quiz") "Révisions et quiz" else if (tab == "Progression") "Ta progression" else "Thèmes et notions", style = MaterialTheme.typography.titleMedium) }
                if (tab == "Quiz") {
                    item { Text("Choisis une notion dans la bibliothèque pour préparer une série de questions. Les quiz complets seront ajoutés avec les premiers chapitres.") }
                } else if (tab == "Progression") {
                    item { Text("Tes notions consultées et maîtrisées apparaîtront ici. La sauvegarde et les objectifs seront intégrés dans la prochaine version.") }
                } else {
                    items(filtered) { topic ->
                        ElevatedCard(onClick = { selected = topic }, modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(14.dp)) {
                                Text(topic, style = MaterialTheme.typography.titleMedium)
                                Text("Ouvrir la fiche pédagogique  →", color = accent)
                            }
                        }
                    }
                }
                selected?.let { topic ->
                    item {
                        ElevatedCard(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(topic, style = MaterialTheme.typography.titleLarge)
                                Text("Fiche sciences : définition, explication, exemples, mots associés et sources. Le contenu détaillé de ce chapitre sera enrichi dans les prochaines mises à jour.")
                                OutlinedButton(onClick = { selected = null }) { Text("Retour à la bibliothèque") }
                            }
                        }
                    }
                }
                item { Text("Leaf School • Socle Kotlin / Jetpack Compose / Material 3", style = MaterialTheme.typography.bodySmall) }
            }
        }
    }
}
