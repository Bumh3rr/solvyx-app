package com.solvyx.ui.screens.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.solvyx.backend.data.model.Achievement
import com.solvyx.ui.components.common.BestStreakBadge
import com.solvyx.ui.components.common.SolvyxCard
import com.solvyx.ui.components.common.StreakFlameBadge
import com.solvyx.ui.components.common.StreakHeatStops
import com.solvyx.ui.components.common.StreakNodeReached
import com.solvyx.ui.components.common.StreakTrackHeight
import com.solvyx.ui.components.common.TrackFlameHead
import com.solvyx.ui.components.common.diasLabel
import com.solvyx.ui.components.common.heatAt
import com.solvyx.ui.components.common.subtituloRacha
import com.solvyx.ui.components.common.textoAvanceRacha
import com.solvyx.ui.theme.StreakFlame
import com.solvyx.ui.theme.TealMedium

/** Diameter of the pending (not-yet-reached) end node of the compact segment. */
private val NodePending: Dp = 9.dp

/**
 * Home's streak card: a quick, compact glance, not the full journey. Instead of the 5
 * milestones (3-7-10-15-30, better seen in detail in Progress — "Mi camino"), the track only
 * shows the **current stretch**: the previous milestone and the next one, with the flame
 * traveling between them.
 *
 * The flame is the living marker over the route: it moves as you advance and only breathes
 * while the streak is active. With streak 0 it turns gray — there's nothing burning to
 * celebrate, and lighting a fire over a day of consumption would be a tone-deaf choice in a
 * harm-reduction app.
 */
@Composable
fun HomeStreakCard(
    streak: Int,
    bestStreak: Int,
    modifier: Modifier = Modifier
) {
    val milestones = Achievement.MILESTONE_DAYS
    val maxMilestone = milestones.last()
    val isActive = streak > 0
    val hasSurpassedAll = streak >= maxMilestone

    // The milestone and progress are derived from `streak`, not trusted from parameters: if the
    // caller passes a `streak` that doesn't match its `nextMilestone`/`milestoneProgress` (e.g. a
    // fixed value for testing), the card would show an impossible text like "0 days left for the
    // milestone of 3" with streak 10. With the same source (MILESTONE_DAYS) they're always
    // consistent with each other.
    val targetMilestone = milestones.firstOrNull { it > streak } ?: maxMilestone
    val prevMilestone = milestones.lastOrNull { it <= streak } ?: 0
    val stepProgress = if (hasSurpassedAll) 1f
        else ((streak - prevMilestone).toFloat() /
            (targetMilestone - prevMilestone).coerceAtLeast(1)).coerceIn(0f, 1f)

    val flameTint by animateColorAsState(
        targetValue = if (isActive) StreakFlame else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = tween(500),
        label = "StreakFlameTint"
    )

    SolvyxCard(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StreakFlameBadge(isActive = isActive, tint = flameTint)

            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    "Racha de bienestar",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                // The number is the protagonist: when it changes, it slides in upward so the
                // progress is felt, not just read.
                AnimatedContent(
                    targetState = streak,
                    transitionSpec = {
                        if (targetState > initialState) {
                            (slideInVertically { it } + fadeIn()) togetherWith
                                (slideOutVertically { -it } + fadeOut())
                        } else {
                            (slideInVertically { -it } + fadeIn()) togetherWith
                                (slideOutVertically { it } + fadeOut())
                        }
                    },
                    label = "StreakCount"
                ) { value ->
                    Text(
                        text = "$value ${diasLabel(value)}",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Text(
                    text = subtituloRacha(streak, bestStreak),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // The record is only shown when it says something the user doesn't already see in
            // the current streak: repeating "Best streak: 1" next to "1 days" is noise.
            if (bestStreak > streak && bestStreak > 0) {
                BestStreakBadge(bestStreak)
            }
        }

        CompactMilestoneTrack(
            prevMilestone = prevMilestone,
            targetMilestone = targetMilestone,
            maxMilestone = maxMilestone,
            stepProgress = stepProgress,
            hasSurpassedAll = hasSurpassedAll,
            isActive = isActive,
            flameTint = flameTint,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(top = 14.dp)
        )

        Text(
            text = textoAvanceRacha(streak, targetMilestone, stepProgress, hasSurpassedAll),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp)
        )
    }
}

/**
 * Compact track: only the current segment (previous milestone → next), not the full journey of
 * the 5 milestones — that lives in Progress ("Mi camino"), meant for a detailed look. The
 * segment takes its color from the same thermal scale as the full track (based on where in the
 * 0-[maxMilestone] journey this stretch falls), so the thermal metaphor isn't lost even though
 * the other milestones aren't shown.
 */
@Composable
private fun CompactMilestoneTrack(
    prevMilestone: Int,
    targetMilestone: Int,
    maxMilestone: Int,
    stepProgress: Float,
    hasSurpassedAll: Boolean,
    isActive: Boolean,
    flameTint: Color,
    modifier: Modifier = Modifier
) {
    val trackColor = MaterialTheme.colorScheme.primaryContainer
    val pendingNode = TealMedium.copy(alpha = 0.45f)

    // Animates from 0 on first composition, just like the full track: without this the segment
    // would appear abruptly and the sense of progress would be lost.
    var started by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { started = true }
    val animatedProgress by animateFloatAsState(
        targetValue = if (started) stepProgress else 0f,
        animationSpec = tween(durationMillis = 900, easing = FastOutSlowInEasing),
        label = "CompactStepProgress"
    )

    Column(modifier) {
        Box(modifier = Modifier.fillMaxWidth().height(StreakTrackHeight)) {
            Canvas(modifier = Modifier.fillMaxWidth().height(StreakTrackHeight)) {
                val y = size.height / 2f
                val startX = StreakNodeReached.toPx() / 2f
                val endX = size.width - StreakNodeReached.toPx() / 2f
                val usable = endX - startX

                drawLine(
                    color = trackColor,
                    start = Offset(startX, y),
                    end = Offset(endX, y),
                    strokeWidth = 6.dp.toPx(),
                    cap = StrokeCap.Round
                )

                if (hasSurpassedAll) {
                    // No next milestone to show: the whole track is painted as achieved.
                    drawLine(
                        color = StreakFlame,
                        start = Offset(startX, y),
                        end = Offset(endX, y),
                        strokeWidth = 6.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                } else {
                    val startColor = heatAt(prevMilestone.toFloat() / maxMilestone, StreakHeatStops)
                    val endColor = heatAt(targetMilestone.toFloat() / maxMilestone, StreakHeatStops)
                    val headX = startX + usable * animatedProgress

                    if (animatedProgress > 0f) {
                        drawLine(
                            brush = Brush.horizontalGradient(
                                colors = listOf(startColor, endColor),
                                startX = startX,
                                endX = headX.coerceAtLeast(startX + 1f)
                            ),
                            start = Offset(startX, y),
                            end = Offset(headX, y),
                            strokeWidth = 6.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }

                    // Anchor nodes at both ends of the segment — always visible regardless of
                    // progress, so the flame always has a clear "from here, to here" to sit on
                    // instead of floating over an empty-looking track right at 0%.
                    drawCircle(
                        color = trackColor,
                        radius = StreakNodeReached.toPx() / 2f + 2.dp.toPx(),
                        center = Offset(startX, y)
                    )
                    drawCircle(
                        color = startColor,
                        radius = StreakNodeReached.toPx() / 2f,
                        center = Offset(startX, y)
                    )

                    drawCircle(
                        color = trackColor,
                        radius = NodePending.toPx() / 2f,
                        center = Offset(endX, y)
                    )
                    drawCircle(
                        color = pendingNode,
                        radius = NodePending.toPx() / 2f,
                        center = Offset(endX, y),
                        style = Stroke(width = 1.5.dp.toPx())
                    )
                }
            }

            if (isActive && !hasSurpassedAll) {
                TrackFlameHead(progress = animatedProgress, tint = flameTint)
            }
        }

        if (!hasSurpassedAll) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "$prevMilestone",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "$targetMilestone",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
