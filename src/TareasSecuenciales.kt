import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println("Login...")
    delay(1000)
    println("Cargando perfil...")
    delay(1000)
    println("Cargando preferencias...")
    delay(1000)
    println("Todo listo!")
}