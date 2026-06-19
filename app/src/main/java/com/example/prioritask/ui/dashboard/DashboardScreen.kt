package com.example.prioritask.ui.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.prioritask.ui.theme.PrioriTaskTheme

@Composable
fun DashboardScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(19.dp)
    ) {

        Text(
            text = "Halo, Bintang 👋",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Senin, 22 Juni 2026",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.padding(12.dp))

        DeadlineCard()

        Spacer(modifier = Modifier.padding(16.dp))

        ScheduleCard()
    }
}

@Composable
fun DeadlineCard() {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "🔥 Deadline Terdekat",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.padding(4.dp))

            Text(
                text = "Laporan Basis Data"
            )

            Text(
                text = "Besok, 23:59"
            )
        }
    }
}

@Composable
fun ScheduleCard() {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "📅 Jadwal Hari Ini",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.padding(4.dp))

            Text(text = "08:00 - Pemrograman Mobile")
            Text(text = "13:00 - Basis Data")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardPreview() {
    PrioriTaskTheme {
        DashboardScreen()
    }
}