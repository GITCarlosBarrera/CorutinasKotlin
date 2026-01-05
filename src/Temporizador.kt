import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        repeat(5) { i ->
            println("Segundos: ${i+1}")
            delay(1000)
        }
    }
    job.join()
}
