package com.leafvibe.leafschool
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
class MainActivity : ComponentActivity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { SchoolHome() } } }
private data class SchoolApp(val name:String,val domain:String,val description:String,val color:Color)
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun SchoolHome() {
 val apps=listOf(
 SchoolApp("LeafSavoir","Recherche transversale","Retrouver des notions et relier les bibliothèques.",Color(0xFF315C70)),
 SchoolApp("LeafScience","Sciences","Explorer les sciences et les expériences.",Color(0xFF39834C)),
 SchoolApp("LeafBiology","Biologie","Comprendre le vivant, l'anatomie et l'écologie.",Color(0xFF2C8B68)),
 SchoolApp("LeafLangue","Langues du monde","Vocabulaire, grammaire et apprentissage multilingue.",Color(0xFFB05C36)),
 SchoolApp("LeafArt","Arts et culture","Découvrir les arts, les techniques et les artistes.",Color(0xFF9A4774)),
 SchoolApp("LeafHistoire","Histoire","Repères, périodes et civilisations.",Color(0xFFB47A31)),
 SchoolApp("LeafAstronomie","Astronomie","Observer le ciel, les étoiles et les planètes.",Color(0xFF354D91)),
 SchoolApp("LeafAstrologie","Astrologie","Étudier les traditions et symboles astrologiques.",Color(0xFF7951A3)),
 SchoolApp("LeafGeographie","Géographie","Pays, cartes, territoires et environnements.",Color(0xFF168A83)),
 SchoolApp("LeafTechnologie","Technologie","Informatique, robotique et conception.",Color(0xFF397E9A))
 )
 var query by remember { mutableStateOf("") }; var selected by remember { mutableStateOf<SchoolApp?>(null) }
 val filtered=apps.filter{it.name.contains(query,true)||it.domain.contains(query,true)||it.description.contains(query,true)}
 MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF315C70))) {
 Scaffold(topBar={TopAppBar(title={Text("LeafSchool")})}) { p ->
 LazyColumn(Modifier.fillMaxSize().padding(p).padding(16.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
 item { Text("Ton espace d’apprentissage",style=MaterialTheme.typography.headlineSmall); Text("Retrouve les applications scolaires Leaf et leurs domaines dans un seul espace.") }
 item { OutlinedTextField(query,{query=it},Modifier.fillMaxWidth(),singleLine=true,label={Text("Rechercher une matière ou une application")}) }
 items(filtered) { app -> ElevatedCard(onClick={selected=app},modifier=Modifier.fillMaxWidth()) { Row(Modifier.padding(14.dp),horizontalArrangement=Arrangement.spacedBy(12.dp)) { Surface(color=app.color,shape=MaterialTheme.shapes.medium,modifier=Modifier.size(12.dp)) {}; Column { Text(app.name,style=MaterialTheme.typography.titleMedium); Text(app.domain); Text(app.description,style=MaterialTheme.typography.bodySmall) } } } }
 selected?.let { app -> item { AlertDialog(onDismissRequest={selected=null},title={Text(app.name)},text={Text("LeafSchool centralise les matières. L'ouverture directe des autres APK et la synchronisation des progressions seront ajoutées dans une prochaine version.")},confirmButton={TextButton(onClick={selected=null}){Text("Fermer")}}) } }
 item { Text("Version 0.1.0 · Catalogue local de démarrage",style=MaterialTheme.typography.labelSmall) }
 }
 }
 }
}
