package coroutines

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers.Default
import kotlinx.coroutines.Dispatchers.Main
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import java.io.DataInput

/*
    val handler = CoroutineExceptionHandler { _, exception->
    println("Error in one of the children: ${exception.message}")
}
 */

fun main() {
    println("Main program starts...${Thread.currentThread().name}")
    val startTime = System.currentTimeMillis()
    val parentJob = CoroutineScope(Default).launch {
        val job1 = async(start = CoroutineStart.LAZY) {  println(getData1(Thread.currentThread().name)) }
        val job2 = async(start = CoroutineStart.LAZY) { println(getData2(Thread.currentThread().name)) }
        val job3 = async(start = CoroutineStart.LAZY) { println(getData3(Thread.currentThread().name)) }

        println("${job1.await()}" + "\n${job2.await()}" + "\n${job3.await()}")
    }
//    runBlocking {
//        parentJob.join()
//    }
    parentJob.invokeOnCompletion {
        it?.let {
            println("Parent job FAILED: ${it.message}")
        } ?: println("Parent job SUCCESS!")
    }

    println("Total time = ${System.currentTimeMillis() - startTime}")
    println("Main program ended...${Thread.currentThread().name}")
}

private suspend fun getData1(threadName: String): String {
    println("Fake work 1 start...${threadName}")
    delay(2000)
    println("Fake work 1 finished...${threadName}")
    return "result 1"
}

private suspend fun getData2(threadName: String): String {
    println("Fake work 2 start...${threadName}")
    // throw Exception("Error while getting the data in getData2()")
    delay(2000)
    println("Fake work 2 finished...${threadName}")
    return "result 2"
}

private suspend fun getData3(threadName: String): String {
    println("Fake work 3 start...${threadName}")
    delay(2000)
    println("Fake work 3 finished...${threadName}")
    return "result 3"
}

private suspend fun setTextOnMainThread(input: String) {
    withContext(Main) {
        // add code to update UI
    }
}