package seminar.task05

data class Student(val name: String, val score: Int)

fun passingNames(students: Sequence<Student>, minScore: Int): Sequence<String> {
    return students
        .filter{it.score >= minScore}
        .map{it.name}
}

fun selectValues(
    source: Sequence<Int>,
    limit: Int,
    predicate: (Int) -> Boolean,
    transform: (Int) -> Int,
): List<Int> {
    require(limit >= 0){
        "Limit must be non-negative"
    }
    if (limit == 0) return emptyList()
    return source
        .takeWhile(predicate)
        .take(limit)
        .map(transform)
        .toList()
}
