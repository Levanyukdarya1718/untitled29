import kotlinx.coroutines.*

fun main() {
    val job = GlobalScope.launch {
        repeat(5) {
            println("Работаю в корутине")
            yield()
        }
    }
    repeat(5) {
        println("Работаю в main")
        Thread.yield()
    }

    runBlocking {
        job.join()
    }
    println("Корутина запущена")

    val result = async {
        println("Начало вычислений")
        delay(1000)
        10
    }.await()

    println("Результат: $result")
}