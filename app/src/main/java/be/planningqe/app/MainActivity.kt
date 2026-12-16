package be.planningqe.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val OwnerBlue = Color(0xFF2878D0)
private val WifePurple = Color(0xFF9B59B6)

private data class AgendaEvent(
    val time: String,
    val title: String,
    val owner: String,
    val color: Color
)

private val sampleEvents = listOf(
    AgendaEvent("09:00", "Rendez-vous", "Moi", OwnerBlue),
    AgendaEvent("13:30", "Activité", "Mon épouse", WifePurple),
    AgendaEvent("18:00", "Dîner à deux", "Commun", Color(0xFF26966F))
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                SharedAgendaScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SharedAgendaScreen() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Planning Q-E") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F8FC))
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Notre agenda", style = MaterialTheme.typography.headlineMedium)
            Text("Aujourd'hui • Aperçu de démonstration")
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                LegendDot(OwnerBlue, "Moi")
                LegendDot(WifePurple, "Mon épouse")
            }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(sampleEvents) { event ->
                    EventCard(event)
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ajouter un événement (prochaine étape)")
            }
            Text(
                "Les événements affichés sont des exemples enregistrés dans l'application.",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Spacer(
            modifier = Modifier
                .padding(end = 6.dp)
                .background(color, CircleShape)
                .padding(6.dp)
        )
        Text(label, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun EventCard(event: AgendaEvent) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(
                modifier = Modifier
                    .background(event.color, RoundedCornerShape(4.dp))
                    .padding(vertical = 22.dp, horizontal = 3.dp)
            )
            Column {
                Text(event.time, color = Color.DarkGray, style = MaterialTheme.typography.labelLarge)
                Text(event.title, style = MaterialTheme.typography.titleMedium)
                Text(event.owner, color = event.color, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
