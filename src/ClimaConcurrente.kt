import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

fun main() = runBlocking {
    val time = measureTimeMillis {
        val temperatura = async { delay(1000); "25°C" }
        val humedad = async { delay(1200); "60%" }
        val viento = async { delay(800); "15 km/h" }

        println("Temperatura: ${temperatura.await()}")
        println("Humedad: ${humedad.await()}")
        println("Viento: ${viento.await()}")
    }
    println("Tiempo total: $time ms")
}
