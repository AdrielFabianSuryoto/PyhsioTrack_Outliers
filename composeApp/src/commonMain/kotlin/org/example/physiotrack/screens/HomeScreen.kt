package org.example.physiotrack.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.PanTool
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.physiotrack.ui.PhysioTokens
import org.example.physiotrack.ui.components.DeviceBanner
import org.example.physiotrack.ui.components.PlanHeroCard
import org.example.physiotrack.ui.components.PremiumCard
import org.example.physiotrack.ui.components.ScreenSectionTitle
import org.example.physiotrack.ui.components.VitalMiniCard
import kotlin.math.roundToInt

@Composable
fun HomeScreen(
    onOpenExerciseLibrary: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(top = 18.dp, bottom = 24.dp),
    ) {
        Text(
            "Good morning",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            "Alex",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))
        DeviceBanner(title = "PhysioTrack Device Connected", trailing = "87%")

        Spacer(Modifier.height(22.dp))
        ScreenSectionTitle(title = "Today's Plan")
        Spacer(Modifier.height(12.dp))
        PlanHeroCard(
            title = "Next Session",
            subtitle = "Shoulder Rotation Series",
            meta = "Duration: 12 min   •   Exercises: 4",
            icon = Icons.Filled.PlayArrow,
        )

        Spacer(Modifier.height(24.dp))
        ScreenSectionTitle(title = "Quick Vitals", trailing = "View All")
        Spacer(Modifier.height(12.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            VitalMiniCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.Favorite,
                badgeBg = PhysioTokens.DangerSoft,
                label = "Heart Rate",
                value = "72 bpm",
            )
            VitalMiniCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.WaterDrop,
                badgeBg = PhysioTokens.PrimarySoft,
                label = "SpO₂",
                value = "98%",
            )
        }

        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            VitalMiniCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.Thermostat,
                badgeBg = ColorSoftOrange,
                label = "Temperature",
                value = "36.8°C",
            )
            VitalMiniCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.Bolt,
                badgeBg = ColorSoftGreen,
                label = "Effort",
                value = "Low",
            )
        }

        Spacer(Modifier.height(14.dp))
        QuickGripTestCard(
            lastKg = 24.5,
            deltaKg = 2.3,
        )

        Spacer(Modifier.height(22.dp))
        ScreenSectionTitle(title = "This Week")
        Spacer(Modifier.height(12.dp))
        CompletedSessionsCard(
            completed = 4,
            total = 6,
        )
    }
}

@Composable
private fun QuickGripTestCard(
    lastKg: Double,
    deltaKg: Double,
) {
    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon badge kiri
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(PhysioTokens.PrimarySoft),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.PanTool,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text("Quick Grip Test", fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(2.dp))
                Text(
                    "Last: ${lastKg} kg",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Trailing delta kanan (+2.3kg) + trending icon
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.TrendingUp,
                    contentDescription = null,
                    tint = Color(0xFF2E7D32),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "+${deltaKg} kg",
                    color = Color(0xFF2E7D32),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun CompletedSessionsCard(
    completed: Int,
    total: Int,
) {
    val progress = if (total <= 0) 0f else (completed.toFloat() / total.toFloat()).coerceIn(0f, 1f)
    val percent = (progress * 100f).roundToInt()

    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        "Completed Sessions",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            "$completed",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            " / $total",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 2.dp)
                        )
                    }
                }

                ProgressRing(
                    progress = progress,
                    percent = percent,
                    modifier = Modifier.size(52.dp)
                )
            }

            Spacer(Modifier.height(12.dp))
            RoundedProgressBar(progress = progress)
        }
    }
}

@Composable
private fun ProgressRing(
    progress: Float,
    percent: Int,
    modifier: Modifier = Modifier,
) {
    // ✅ ambil colorScheme DI CONTEXT @Composable
    val trackColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.18f)
    val ringColor = MaterialTheme.colorScheme.primary
    val textStyle = MaterialTheme.typography.labelSmall
    val textColor = MaterialTheme.colorScheme.onSurface

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = 6.dp.toPx()
            val diameter = size.minDimension
            val inset = stroke / 2f
            val arcSize = androidx.compose.ui.geometry.Size(diameter - stroke, diameter - stroke)

            // Track
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = androidx.compose.ui.geometry.Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )

            // Progress
            drawArc(
                color = ringColor,
                startAngle = -90f,
                sweepAngle = 360f * progress.coerceIn(0f, 1f),
                useCenter = false,
                topLeft = androidx.compose.ui.geometry.Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
        }

        Text(
            text = "$percent%",
            style = textStyle,
            fontWeight = FontWeight.SemiBold,
            color = textColor
        )
    }
}


@Composable
private fun RoundedProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    val p = progress.coerceIn(0f, 1f)

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(8.dp)
            .clip(RoundedCornerShape(999.dp))
            .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.12f))
    ) {
        val w = maxWidth * p
        Box(
            modifier = Modifier
                .height(8.dp)
                .width(w)
                .clip(RoundedCornerShape(999.dp))
                .background(MaterialTheme.colorScheme.primary)
        )
    }
}

// pastel tambahan, biar mirip desain
private val ColorSoftGreen = Color(0xFFE9F8EE)
private val ColorSoftOrange = Color(0xFFFFF4DB)
