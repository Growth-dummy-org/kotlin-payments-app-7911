// Kotlin payments application (build variant 1)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Payments(val id: Int, val name: String, val priority: String? = null)

fun main() {
    val items = mutableListOf<Payments>()
    items.add(Payments(1, "first"))

    val first: Payments? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
