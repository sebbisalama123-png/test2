/**
 * You can edit, run, and share this code.
 * play.kotlinlang.org
 */
fun main(){
    fun TransactionFee(amount: Int): String {
        return when(amount) {
            in 0..5000 -> "500"
            in 5001..50000 -> "1500"
            else -> "Invalid"

        }
    }
    println("Fee is ${TransactionFee(30000 + 1500)}")
}