package coroutines

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.Default
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

/*

                      ---- IMPORTANT ----
   # Basically we use small tasks operations on the main thread
   now if we want to operate tasks such as File downloading or uploading,
   Databases queries, or Network operations we have to use a background thread
   or let's say we have to use coroutines.

   # Creating many background thread is not a solution, with just one background thread
   we can perform so many operations.

   # Code executed in parallel means executed concurrently. it means it doesn't wait for
   code in the background thread to finish.

   # Main coroutines scope is used only in Android studio not with IntelliJ IDE.

   # IO coroutines scope is used to get data from the internet, or Databases tasks.

   # Default coroutines scope means doing heavy work.

   # Coroutines builders are functions within which you can create coroutines;
   We have 3 coroutines builders: Launch, async and runBlocking.

*/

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
    val parentJob = CoroutineScope(Default).launch {
        val job1 = launch {
            val result1 = getData1(Thread.currentThread().name)
            println(result1)
        }
        // job1.join()
        val job2 = launch {
            val result2 = getData2(Thread.currentThread().name)
            println(result2)
        }
    }
    runBlocking {
        parentJob.join()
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
    delay(2000)
    println("Fake work 2 finished...${threadName}")
    return "result 2"
}