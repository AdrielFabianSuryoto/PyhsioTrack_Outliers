package org.example.physiotrack.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.example.physiotrack.ui.components.PremiumCard
import org.example.physiotrack.ui.components.PremiumCardClickable
import kotlin.math.roundToInt

@Composable
fun ProgressScreen(
    onOpenTherapistFeedback: () -> Unit,
) {
    // ---- dummy data (nanti sambungkan ke data asli) ----
    val totalSessions = 18
    val adherence = 0.83f

    val gripKg = listOf(22f, 22.8f, 23.4f, 24.1f, 24.8f)
    val gripDelta = +2.7f

    // Weekly Adherence: Completed vs Target (sesuai desain)
    val weeklyCompleted = listOf(5, 6, 4, 6, 2)
    val weeklyTarget = 6
    val weekLabels = listOf("W1", "W2", "W3", "W4", "W5")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(top = 18.dp, bottom = 28.dp),
    ) {
        Text("Progress", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text(
            "Track your rehabilitation journey",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(18.dp))

        // ===== KPI BIG CARDS =====
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            BigKpiCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.CalendarMonth,
                iconBg = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                iconTint = MaterialTheme.colorScheme.primary,
                label = "Total Sessions",
                value = "$totalSessions"
            )
            BigKpiCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.TrendingUp,
                iconBg = Color(0xFFDFF7E7),
                iconTint = Color(0xFF1E8E3E),
                label = "Adherence",
                value = "${(adherence * 100).roundToInt()}%"
            )
        }

        Spacer(Modifier.height(22.dp))

        // ===== GRIP TREND =====
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Grip Strength Trend",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.TrendingUp,
                    contentDescription = null,
                    tint = Color(0xFF1E8E3E),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "${if (gripDelta >= 0) "+" else ""}$gripDelta kg",
                    color = Color(0xFF1E8E3E),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(Modifier.height(10.dp))

        PremiumCard(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(14.dp)) {
                GripLineChart(
                    values = gripKg,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    "Measured in kilograms (kg)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        // ===== WEEKLY ADHERENCE (seperti desain) =====
        Text("Weekly Adherence", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(10.dp))

        PremiumCard(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(14.dp)) {
                WeeklyAdherenceChart(
                    completed = weeklyCompleted,
                    target = weeklyTarget,
                    weekLabels = weekLabels,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(170.dp)
                )

                Spacer(Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LegendDot(color = Color(0xFF34C759))
                    Spacer(Modifier.width(8.dp))
                    Text("Completed", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.width(18.dp))
                    LegendDot(color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.25f))
                    Spacer(Modifier.width(8.dp))
                    Text("Target", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        Spacer(Modifier.height(22.dp))

        // ===== MILESTONES (SECTION SENDIRI) =====
        Text("Milestones", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(10.dp))

        MilestoneAchievedCard(
            icon = Icons.Filled.EmojiEvents,
            title = "30 Days Streak",
            subtitle = "Achieved • Dec 15"
        )
        Spacer(Modifier.height(12.dp))

        MilestoneProgressCard(
            icon = Icons.Filled.MilitaryTech,
            title = "100 Sessions",
            progressText = "18 / 100",
            progress = 0.18f
        )
        Spacer(Modifier.height(12.dp))

        MilestoneAchievedCard(
            icon = Icons.Filled.EmojiEvents,
            title = "Grip +5kg",
            subtitle = "Achieved • Dec 10"
        )

        Spacer(Modifier.height(22.dp))

        // ===== THERAPIST FEEDBACK (SECTION TERPISAH) =====
        Text("Therapist Feedback", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(10.dp))

        TherapistFeedbackEntryCard(
            count = 2,
            onClick = onOpenTherapistFeedback
        )

        Spacer(Modifier.height(10.dp))
    }
}

/* ---------------- KPI big card ---------------- */

@Composable
private fun BigKpiCard(
    modifier: Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconBg: Color,
    iconTint: Color,
    label: String,
    value: String,
) {
    PremiumCard(modifier = modifier) {
        Column(Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(20.dp))
            }

            Spacer(Modifier.height(12.dp))
            Text(
                label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(6.dp))
            Text(
                value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/* ---------------- Weekly adherence chart (Completed vs Target) ---------------- */

@Composable
private fun WeeklyAdherenceChart(
    completed: List<Int>,
    target: Int,
    weekLabels: List<String>,
    modifier: Modifier = Modifier
) {
    val yMax = target.coerceAtLeast((completed.maxOrNull() ?: target)).coerceAtLeast(1)
    val n = completed.size.coerceAtMost(weekLabels.size)

    Row(modifier = modifier) {
        // Y-axis labels (0..6) mirip desain
        Column(
            modifier = Modifier
                .width(24.dp)
                .height(170.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.End
        ) {
            Text("$yMax", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("${(yMax * 2) / 3}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("${yMax / 3}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("0", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }

        Spacer(Modifier.width(8.dp))

        Column(Modifier.weight(1f)) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp)
            ) {
                val w = size.width
                val h = size.height
                if (n <= 0) return@Canvas

                val gap = 14f
                val barW = ((w - gap * (n - 1)) / n).coerceAtLeast(10f)

                val trackCol = Color(0xFFE8E8E8).copy(alpha = 0.45f)
                val targetCol = Color(0xFFBDBDBD).copy(alpha = 0.30f)
                val doneCol = Color(0xFF34C759)

                // column tracks
                for (i in 0 until n) {
                    val x = i * (barW + gap)
                    drawRoundRect(
                        color = trackCol,
                        topLeft = Offset(x, 0f),
                        size = Size(barW, h),
                        cornerRadius = CornerRadius(12f, 12f)
                    )
                }

                // target + completed bars
                for (i in 0 until n) {
                    val x = i * (barW + gap)
                    val tH = (target.toFloat() / yMax.toFloat()).coerceIn(0f, 1f) * h
                    val cH = (completed[i].toFloat() / yMax.toFloat()).coerceIn(0f, 1f) * h

                    drawRoundRect(
                        color = targetCol,
                        topLeft = Offset(x, h - tH),
                        size = Size(barW, tH),
                        cornerRadius = CornerRadius(12f, 12f)
                    )
                    drawRoundRect(
                        color = doneCol,
                        topLeft = Offset(x, h - cH),
                        size = Size(barW, cH),
                        cornerRadius = CornerRadius(12f, 12f)
                    )
                }

                // axis
                drawLine(
                    color = Color(0xFFBDBDBD).copy(alpha = 0.65f),
                    start = Offset(0f, h),
                    end = Offset(w, h),
                    strokeWidth = 1.4f
                )
            }

            Spacer(Modifier.height(6.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                for (i in 0 until n) {
                    Text(
                        weekLabels[i],
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

@Composable
private fun LegendDot(color: Color) {
    Box(
        modifier = Modifier
            .size(10.dp)
            .clip(CircleShape)
            .background(color)
    )
}

/* ---------------- Milestones cards ---------------- */

@Composable
private fun MilestoneAchievedCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
) {
    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFDFF7E7)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color(0xFF1E8E3E), modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(title, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(2.dp))
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Color(0xFF1E8E3E))
            }
        }
    }
}

@Composable
private fun MilestoneProgressCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    progressText: String,
    progress: Float,
) {
    val p = progress.coerceIn(0f, 1f)

    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.10f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(title, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(2.dp))
                    Text(progressText, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Spacer(Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(999.dp))
                    .background(MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.12f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(p)
                        .height(6.dp)
                        .clip(RoundedCornerShape(999.dp))
                        .background(MaterialTheme.colorScheme.primary)
                )
            }
        }
    }
}

/* ---------------- Therapist Feedback entry card ---------------- */

@Composable
private fun TherapistFeedbackEntryCard(
    count: Int,
    onClick: () -> Unit,
) {
    PremiumCardClickable(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.ChatBubbleOutline,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text("Therapist Feedback", fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(2.dp))
                Text(
                    "$count new reviews",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "$count",
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/* ---------------- Grip line chart (simple) ---------------- */

@Composable
private fun GripLineChart(
    values: List<Float>,
    modifier: Modifier = Modifier,
) {
    val grid = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.18f)
    val axis = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f)
    val line = MaterialTheme.colorScheme.primary

    val minY = (values.minOrNull() ?: 0f)
    val maxY = (values.maxOrNull() ?: 1f)
    val pad = 1.2f
    val yMin = minY - pad
    val yMax = maxY + pad

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val left = 12f
        val right = 12f
        val top = 12f
        val bottom = 18f

        val plotW = w - left - right
        val plotH = h - top - bottom

        // grid horizontal
        val gridLines = 4
        for (i in 0..gridLines) {
            val y = top + (plotH * i / gridLines)
            drawLine(
                color = grid,
                start = Offset(left, y),
                end = Offset(left + plotW, y),
                strokeWidth = 1.2f
            )
        }

        // axis bottom
        drawLine(
            color = axis,
            start = Offset(left, top + plotH),
            end = Offset(left + plotW, top + plotH),
            strokeWidth = 1.4f
        )

        if (values.size < 2) return@Canvas

        fun xAt(i: Int): Float = left + plotW * (i.toFloat() / (values.size - 1).toFloat())
        fun yAt(v: Float): Float {
            val t = ((v - yMin) / (yMax - yMin)).coerceIn(0f, 1f)
            return top + plotH * (1f - t)
        }

        val pts = values.mapIndexed { i, v -> Offset(xAt(i), yAt(v)) }

        for (i in 0 until pts.lastIndex) {
            drawLine(
                color = line,
                start = pts[i],
                end = pts[i + 1],
                strokeWidth = 3.5f,
                cap = StrokeCap.Round
            )
        }

        pts.forEach {
            drawCircle(color = line, radius = 5.5f, center = it)
        }
    }
}
