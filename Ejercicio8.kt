// PROBLEMA 8
// Pregunta:
// ¿Puedes aplicar buenas prácticas de nombres?

fun main() {
    val steps = 4000
    val caloriesBurned = pedometerStepsToCalories(steps)

    println("Walking $steps steps burns $caloriesBurned calories")
}

fun pedometerStepsToCalories(numberOfSteps: Int): Double {
    val caloriesBurnedPerStep = 0.04
    return numberOfSteps * caloriesBurnedPerStep
}