@file:OptIn(ExperimentalMaterial3Api::class)

package org.example.physiotrack.training

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import kotlinx.coroutines.delay
import org.example.physiotrack.model.Exercise
import org.example.physiotrack.ui.components.PremiumCard
import org.example.physiotrack.ui.components.PremiumCardClickable
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.foundation.layout.navigationBarsPadding

@Composable
actual fun TrainingSessionScreen(
    exercise: Exercise,
    onBack: () -> Unit,
    onFinish: () -> Unit,
) {
    val context = LocalContext.current

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED,
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { granted -> hasCameraPermission = granted },
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(exercise.title, fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (!hasCameraPermission) {
                PremiumCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Camera access is required for motion tracking.")
                    Spacer(Modifier.height(8.dp))
                    PremiumCardClickable(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { permissionLauncher.launch(Manifest.permission.CAMERA) },
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.CameraAlt, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.size(10.dp))
                            Text("Grant Camera Permission", fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
                return@Column
            }

            SessionBody(
                exercise = exercise,
                onFinish = onFinish,
            )
        }
    }
}

@Composable
private fun SessionBody(
    exercise: Exercise,
    onFinish: () -> Unit,
) {
    var running by remember { mutableStateOf(false) }
    var rep by remember { mutableStateOf(0) }
    var set by remember { mutableStateOf(1) }
    var feedback by remember { mutableStateOf("Align your shoulders with the guide") }

    val feedbackLoop = listOf(
        "Good posture — keep your back straight",
        "Slow down a little for better control",
        "Raise your shoulder slightly higher",
        "Great! Hold the position for 1 second",
        "Relax shoulders — avoid hunching",
    )

    LaunchedEffect(running) {
        var idx = 0
        while (running) {
            delay(1500)
            feedback = feedbackLoop[idx % feedbackLoop.size]
            idx++
            delay(1500)
            rep += 1
            if (rep >= 10) {
                rep = 0
                set += 1
                if (set > 3) {
                    running = false
                    feedback = "Session complete!"
                } else {
                    feedback = "Rest 20s • Next set starting"
                }
            }
        }
    }

    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Text("Live Camera", fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp),
        ) {
            CameraXPreview(modifier = Modifier.fillMaxSize())

            // Overlay (ML stub)
            PremiumCard(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(10.dp),
            ) {
                Text("Front camera", style = MaterialTheme.typography.labelMedium)
                Text("ML: stub", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }

    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Text("Feedback", fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(6.dp))
        Text(feedback, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(10.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Set: $set/3", fontWeight = FontWeight.SemiBold)
            Text("Reps: $rep/10", fontWeight = FontWeight.SemiBold)
        }
    }

    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        PremiumCardClickable(modifier = Modifier.weight(1f), onClick = { running = !running }) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    if (running) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                )
                Spacer(Modifier.size(10.dp))
                Text(if (running) "Pause" else "Start", fontWeight = FontWeight.SemiBold)
            }
        }
        PremiumCardClickable(modifier = Modifier.weight(1f), onClick = onFinish) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.size(10.dp))
                Text("Finish", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun CameraXPreview(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val cameraProviderFuture = remember { ProcessCameraProvider.getInstance(context) }
    var cameraProvider by remember { mutableStateOf<ProcessCameraProvider?>(null) }

    val previewView = remember {
        PreviewView(context).apply {
            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
            scaleType = PreviewView.ScaleType.FILL_CENTER
            // Mirror for front camera.
            scaleX = -1f
        }
    }

    DisposableEffect(Unit) {
        val executor = ContextCompat.getMainExecutor(context)
        val listener = Runnable {
            cameraProvider = cameraProviderFuture.get()
        }
        cameraProviderFuture.addListener(listener, executor)
        onDispose { /* no-op */ }
    }

    DisposableEffect(cameraProvider, lifecycleOwner) {
        val provider = cameraProvider ?: return@DisposableEffect onDispose { }

        val preview = Preview.Builder().build().also {
            it.setSurfaceProvider(previewView.surfaceProvider)
        }

        val selector = CameraSelector.Builder()
            .requireLensFacing(CameraSelector.LENS_FACING_FRONT)
            .build()

        provider.unbindAll()
        runCatching {
            provider.bindToLifecycle(lifecycleOwner, selector, preview)
        }

        onDispose {
            runCatching { provider.unbindAll() }
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { previewView },
    )
}
