import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        while (isActive) {
            println("Tienes una notificación.")
            delay(2000)
        }
    }

    delay(7000)
    job.cancelAndJoin()
    println("Usuario desconectado")
    println("Notificaciones detenidas")
}
