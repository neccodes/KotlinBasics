package coroutines

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.Default
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withTimeout
import kotlinx.coroutines.withTimeoutOrNull

val handler = CoroutineExceptionHandler { _, exception->
    println("Error in one of the children: ${exception.message}")
}

fun main(args: Array<String>) {
    // Executed on the main thread
    println("Main program starts...${Thread.currentThread().name}")

    /*
        thread {
            println("Fake work starts...${Thread.currentThread().name}")
            Thread.sleep(2000) // pretending to do some tasks
            println("Fake work finished...${Thread.currentThread().name}")
        }


        val parentJob = CoroutineScope(Default).launch {
            println("Fake work starts...${Thread.currentThread().name}")
            delay(2000) // pretending to do some tasks
            println("Fake work finished...${Thread.currentThread().name}")
        }
        runBlocking {
            parentJob.join()
        }
    */
    val startTime = System.currentTimeMillis()
    val parentJob = CoroutineScope(Default).launch(handler) {
        supervisorScope {
            val job1 = launch {  // we mention how many times it should take.
                /*
                    if (!isActive) {
                        return@launch // this means we are going to break this coroutine
                    }
                */
                /*
                    try {
                        println(getData1(Thread.currentThread().name))
                    } catch (ex: CancellationException) {
                        println("Exception caught safely: ${ex.message}")
                    } finally {
                        println("Resource closed safely")
                    }
                */
                println(getData1(Thread.currentThread().name))
            }
            // job1.cancel(CancellationException("My own error message."))
            // job1.join()
            val job2 = launch {
                println(getData2(Thread.currentThread().name))
            }
            // println(jobDeferred1.await() + "\n${jobDeferred2.await()}")
            val job3 = launch {
                println(getData3(Thread.currentThread().name))
            }
        }
    }
    runBlocking {
        parentJob.join()
    }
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
    throw Exception("Error while getting the data in getData1()")
    delay(2000)
    println("Fake work 1 finished...${threadName}")
    return "result 1"
}

private suspend fun getData2(threadName: String): String {
    println("Fake work 2 start...${threadName}")
    throw Exception("Error while getting the data in getData2()")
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