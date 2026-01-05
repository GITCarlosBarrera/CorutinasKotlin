import kotlinx.coroutines.*

fun main() = runBlocking {
    val archivos = listOf("archivo1", "archivo2", "archivo3")
    val jobs = archivos.map { archivo ->
        launch {
            println("Descargando $archivo...")
            delay(1000)
            println("$archivo descargado")
        }
    }
    jobs.forEach { it.join() }
}
