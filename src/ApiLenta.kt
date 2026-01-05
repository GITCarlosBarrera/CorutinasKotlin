import kotlinx.coroutines.*

suspend fun fetchUserData(): String {
    delay(1500)
    return "User: carbarbab"
}

fun main() = runBlocking {
    val data = fetchUserData()
    println(data)
}
