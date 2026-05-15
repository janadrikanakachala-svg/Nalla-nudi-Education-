package com.example.nallanudieducation.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.startQuiz()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Knowledge Quiz 🧠") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            when (val s = state) {
                is QuizState.Loading -> CircularProgressIndicator()
                is QuizState.Active -> {
                    val currentQuestion = s.questions[s.currentIndex]
                    
                    Text(
                        text = "Question ${s.currentIndex + 1} of ${s.questions.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    
                    LinearProgressIndicator(
                        progress = { (s.currentIndex + 1).toFloat() / s.questions.size },
                        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
                    )

                    Text(
                        text = "What is the meaning of:",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    
                    Text(
                        text = currentQuestion.term.englishTerm,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    currentQuestion.options.forEach { option ->
                        Button(
                            onClick = { viewModel.submitAnswer(option) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            shape = MaterialTheme.shapes.medium,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        ) {
                            Text(
                                text = option,
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
                is QuizState.Finished -> {
                    Icon(
                        imageVector = Icons.Default.CheckCircle, // Manually imported if needed
                        contentDescription = null,
                        modifier = Modifier.size(100.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Quiz Finished!",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Your Score: ${s.score} / ${s.total}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    Button(onClick = { viewModel.startQuiz() }) {
                        Text("Try Again")
                    }
                    TextButton(onClick = onBack) {
                        Text("Back to Dashboard")
                    }
                }
            }
        }
    }
}
