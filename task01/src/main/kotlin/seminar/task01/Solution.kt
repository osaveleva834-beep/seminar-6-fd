package seminar.task01

fun applyTwice(value: Int, operation: (Int) -> Int): Int {
    return operation(operation(value))
}

fun <T, R> transformList(values: List<T>, transform: (T) -> R): List<R> {
    return values.map(transform)

}

fun normalizeName(name: String): String {
    return name.trim().lowercase()
}

fun normalizeNames(names: List<String>): List<String> {
    return transformList(values = names, transform = ::normalizeName)
}
