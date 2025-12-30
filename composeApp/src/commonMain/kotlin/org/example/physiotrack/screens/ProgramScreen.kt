package org.example.physiotrack.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.physiotrack.ui.components.PremiumCard
import androidx.compose.foundation.clickable
import androidx.compose.foundation.verticalScroll

@Composable
fun ProgramScreen(
    onStartTraining: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(top = 18.dp, bottom = 24.dp),
    ) {
        // Header
        Text("My Program", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Text(
            "Week 3 of 12 • Post-surgery rehabilitation",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(16.dp))

        // KPI row (✅ seragam + teks aman)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            KpiCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.LocalFireDepartment,
                iconTint = Color(0xFFFF6D3D),
                label = "Streak",
                value = "7 days",
            )
            KpiCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.CalendarMonth,
                iconTint = MaterialTheme.colorScheme.primary,
                label = "This Week",
                value = "2/6",
            )
            KpiCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.TrendingUp,
                iconTint = MaterialTheme.colorScheme.primary,
                label = "Total",
                value = "18",
            )
        }

        Spacer(Modifier.height(18.dp))

        // This Week section
        Text("This Week", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(10.dp))

        PremiumCard(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(14.dp)) {
                WeekDayScroller(
                    days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"),
                    state = listOf(
                        DayState.Done, DayState.Done, DayState.Today,
                        DayState.Pending, DayState.Pending, DayState.Pending, DayState.Pending
                    ),
                )

                Spacer(Modifier.height(12.dp))

                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "Weekly Progress",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        "33%",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(Modifier.height(8.dp))
                RoundedProgressBar(progress = 0.33f)
            }
        }

        Spacer(Modifier.height(18.dp))

        // Today's sessions
        Text("Today's Sessions", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(10.dp))

        SessionCard(
            time = "10:00 AM",
            title = "Shoulder Rotation Series",
            meta = "12 min   •   4 exercises",
            onStart = { onStartTraining("shoulder_rotation_series") }
        )
        Spacer(Modifier.height(12.dp))
        SessionCard(
            time = "03:00 PM",
            title = "Grip Strength Training",
            meta = "8 min   •   3 exercises",
            onStart = { onStartTraining("grip_strength_training") }
        )

        Spacer(Modifier.height(18.dp))

        // Recovery suggestion
        Text("Recovery Suggestion", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(10.dp))
        RecoverySuggestionCard(
            title = "1 missed session yesterday",
            body = "You can make it up today or continue with today's plan. Consistency matters more than perfection.",
            cta = "Add to today"
        )
    }
}

/* ---------------- KPI ---------------- */

@Composable
private fun KpiCard(
    modifier: Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    label: String,
    value: String,
) {
    // ✅ paksa tinggi sama + label bisa 2 baris biar tidak kepotong
    PremiumCard(modifier = modifier.height(150.dp)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(18.dp))
            Spacer(Modifier.height(8.dp))
            Text(
                label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 14.sp
            )
            Spacer(Modifier.height(8.dp))
            Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        }
    }
}

/* ---------------- This Week scroller ---------------- */

private enum class DayState { Done, Today, Pending }

@Composable
private fun WeekDayScroller(
    days: List<String>,
    state: List<DayState>,
) {
    val scroll = rememberScrollState()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(scroll),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        days.forEachIndexed { idx, day ->
            val s = state.getOrNull(idx) ?: DayState.Pending
            WeekDayChip(day = day, state = s)
        }
    }
}

@Composable
private fun WeekDayChip(
    day: String,
    state: DayState,
) {
    val ringColor = when (state) {
        DayState.Done -> Color(0xFF34C759)
        DayState.Today -> MaterialTheme.colorScheme.primary
        DayState.Pending -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.25f)
    }
    val fillColor = when (state) {
        DayState.Done -> Color(0xFFE7F7EC)
        DayState.Today -> MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
        DayState.Pending -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.08f)
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            day,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(fillColor)
                .border(2.dp, ringColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            if (state == DayState.Done) {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = null,
                    tint = ringColor,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

/* ---------------- Progress bar ---------------- */

@Composable
private fun RoundedProgressBar(progress: Float) {
    val p = progress.coerceIn(0f, 1f)
    BoxWithConstraints(
        modifier = Modifier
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

/* ---------------- Session cards ---------------- */

@Composable
private fun SessionCard(
    time: String,
    title: String,
    meta: String,
    onStart: () -> Unit,
) {
    PremiumCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(time, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(4.dp))
                Text(title, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(6.dp))
                Text(meta, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            Spacer(Modifier.width(12.dp))

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(horizontal = 14.dp, vertical = 8.dp)
                    .clickable { onStart() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Start",
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

/* ---------------- Recovery suggestion ---------------- */

@Composable
private fun RecoverySuggestionCard(
    title: String,
    body: String,
    cta: String,
) {
    val bg = Color(0xFFFFF4D6)
    val border = Color(0xFFE9C978)
    val text = Color(0xFF8A6A1F)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .border(1.dp, border, RoundedCornerShape(14.dp))
            .padding(14.dp)
    ) {
        Row(verticalAlignment = Alignment.Top) {
            Icon(
                imageVector = Icons.Filled.CalendarMonth,
                contentDescription = null,
                tint = text,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(10.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold, color = text)
                Spacer(Modifier.height(4.dp))
                Text(body, style = MaterialTheme.typography.bodySmall, color = text)
                Spacer(Modifier.height(10.dp))
                Text(
                    cta,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = text
                )
            }
        }
    }
}
