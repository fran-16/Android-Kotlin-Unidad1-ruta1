// PROBLEMA 7
// Pregunta:
// ¿Puedes usar parámetros y un valor por defecto?

fun main() {
    println(displayAlertMessage(emailId = "user_one@gmail.com"))
    println()
    println(displayAlertMessage("Windows", "user_two@gmail.com"))
    println()
    println(displayAlertMessage("Mac OS", "user_three@gmail.com"))
}

fun displayAlertMessage(
    operatingSystem: String = "Unknown OS",
    emailId: String
): String {
    return "There's a new sign-in request on $operatingSystem for your Google Account $emailId."
}