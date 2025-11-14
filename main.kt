fun isPrime(n: Int): Boolean {
    if (n <= 1) return false
    var i = 2
    while (i * i <= n) {
        if (n % i == 0) return false
        i++
    }
    return true
}

fun findFirstNPrimes(n: Int): List<Int> {
    val primes = mutableListOf<Int>()
    var number = 1
    while (primes.size < n) {
        if (isPrime(number)) {
            primes.add(number)
        }
        number++
    }
    return primes
}

fun createFirstNEvenNumbers(n: Int): List<Int> {
    // The first n even numbers (starting from 2) are 2*1, 2*2, ..., 2*n
    return List(n) { index -> 2 * (index + 1) }
}

fun main() {
    val count = 50

    // 1. Find the first 50 prime numbers and store them in a list.
    val primeList = findFirstNPrimes(count).toMutableList()

    // 2. Print that list.
    println("--- First $count Prime Numbers ---")
    println(primeList)
    println()

    // 3. Creates a list of the first 50 even numbers.
    val evenList = createFirstNEvenNumbers(count)

    // 4. Adds them to the prime list.
    primeList.addAll(evenList)

    // 5. Prints the combined list.
    println("--- Combined List (First $count Primes + First $count Even) ---")
    println(primeList)
    println()

    // Optional: Print total size for verification
    println("Total elements in combined list: ${primeList.size}")
}
