package com.example.prioritask.ui.task

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

data class Task(
    val title: String,
    val deadline: String
)

@Composable
fun TaskScreen() {

    val tasks = listOf(
        Task("Laporan Basis Data", "Besok, 23:59"),
        Task("Presentasi UI/UX", "3 hari lagi"),
        Task("Tugas Pemrograman Mobile", "5 hari lagi"),
        Task("Laporan Jaringan Komputer", "6 hari lagi"),
        Task("Praktikum Basis Data", "1 minggu lagi"),
        Task("Tugas UI/UX", "1 minggu lagi"),
        Task("Laporan Kewirausahaan", "2 minggu lagi"),
        Task("Proyek Akhir", "3 minggu lagi"),
        Task("Tugas Essay Bahasa Inggris", "4 Hari Lagi"),
        Task("Tugas PPT Bahasa Inggris", "4 Hari Lagi"),
        Task("Tugas Laporan Bahasa Inggris", "4 Hari Lagi"),
        Task("UTS Kelas C", "6 Hari Lagi")



    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(tasks) { task ->
            TaskCard(task)
        }
    }
}

@Composable
fun TaskCard(task: Task) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.2f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = task.title,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = task.deadline,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}