package org.example.physiotrack.app

sealed interface Route {
    data object Welcome : Route
    data object AuthChoice : Route
    data object OnboardingProfile : Route
    data object OnboardingBaseline : Route

    data class Main(val tab: MainTab) : Route
    data object ExerciseLibrary : Route
    data class ExerciseDetail(val exerciseId: String) : Route
    data class TrainingSession(val exerciseId: String) : Route

    data object TherapistFeedback : Route
    data object HelpCenter : Route
}
