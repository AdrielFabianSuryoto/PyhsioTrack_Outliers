package org.example.physiotrack.app

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import org.example.physiotrack.model.SampleData
import org.example.physiotrack.screens.AuthChoiceScreen
import org.example.physiotrack.screens.BaselineAssessmentScreen
import org.example.physiotrack.screens.ExerciseDetailScreen
import org.example.physiotrack.screens.ExerciseLibraryScreen
import org.example.physiotrack.screens.HelpCenterScreen
import org.example.physiotrack.screens.MainScaffold
import org.example.physiotrack.screens.OnboardingProfileScreen
import org.example.physiotrack.screens.TherapistFeedbackScreen
import org.example.physiotrack.screens.WelcomeScreen
import org.example.physiotrack.training.TrainingSessionScreen
import org.example.physiotrack.ui.PhysioTheme

@Composable
fun PhysioTrackApp() {
    val nav = rememberAppNavigator()

    // ✅ Theme state (dipakai oleh Profile "Appearance")
    var isDarkTheme by rememberSaveable { mutableStateOf(false) }

    // ⚠️ Penting: PhysioTheme harus support parameter darkTheme.
    // Kalau PhysioTheme kamu belum ada parameter ini, lihat patch kecil di bawah.
    PhysioTheme(darkTheme = isDarkTheme) {
        when (val route = nav.current) {

            Route.Welcome -> WelcomeScreen(
                onGetStarted = { nav.push(Route.AuthChoice) }
            )

            Route.AuthChoice -> AuthChoiceScreen(
                onLogin = { nav.replaceAll(Route.Main(MainTab.Home)) },
                onCreateAccount = { nav.push(Route.OnboardingProfile) },
            )

            Route.OnboardingProfile -> OnboardingProfileScreen(
                onBack = { nav.pop() },
                onContinue = { nav.push(Route.OnboardingBaseline) },
            )

            Route.OnboardingBaseline -> BaselineAssessmentScreen(
                onBack = { nav.pop() },
                onStartAssessment = { nav.replaceAll(Route.Main(MainTab.Home)) },
                onSkip = { nav.replaceAll(Route.Main(MainTab.Home)) }
            )

            // ✅ NEW: Help Center
            Route.HelpCenter -> HelpCenterScreen(
                onBack = { nav.pop() },
                onContactEmail = { /* TODO: integrasi */ },
                onContactCall = { /* TODO: integrasi */ },
                onContactChat = { /* TODO: integrasi */ },
            )

            // ✅ Therapist Feedback screen
            Route.TherapistFeedback -> TherapistFeedbackScreen(
                onBack = { nav.pop() }
            )

            is Route.Main -> MainScaffold(
                tab = route.tab,
                onTabSelected = { nav.replace(Route.Main(it)) },
                onOpenExerciseLibrary = { nav.push(Route.ExerciseLibrary) },
                onOpenExerciseDetail = { id -> nav.push(Route.ExerciseDetail(id)) },
                onStartTraining = { id -> nav.push(Route.TrainingSession(id)) },
                onOpenTherapistFeedback = { nav.push(Route.TherapistFeedback) },

                // ✅ Profile actions
                isDarkTheme = isDarkTheme,
                onToggleTheme = { isDarkTheme = !isDarkTheme },
                onOpenHelpCenter = { nav.push(Route.HelpCenter) },
            )

            Route.ExerciseLibrary -> ExerciseLibraryScreen(
                onBack = { nav.pop() },
                onOpenExercise = { id -> nav.push(Route.ExerciseDetail(id)) },
            )

            is Route.ExerciseDetail -> {
                val exercise = SampleData.exerciseById(route.exerciseId)
                ExerciseDetailScreen(
                    exercise = exercise,
                    onBack = { nav.pop() },
                    onStartSession = { nav.push(Route.TrainingSession(route.exerciseId)) },
                )
            }

            is Route.TrainingSession -> {
                val exercise = SampleData.exerciseById(route.exerciseId)
                TrainingSessionScreen(
                    exercise = exercise,
                    onBack = { nav.pop() },
                    onFinish = { nav.pop() },
                )
            }
        }
    }
}
