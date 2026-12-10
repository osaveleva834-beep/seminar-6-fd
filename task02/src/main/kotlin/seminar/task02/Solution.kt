package seminar.task02

data class Product(val name: String, val price: Int, val inStock: Boolean)

fun affordableNames(products: List<Product>, maxPrice: Int): List<String> {
    return products
        .filter{ it.inStock && it.price<= maxPrice}.map{it.name}
}


fun validScores(raw: List<String>): List<Int> {
    return raw.mapNotNull { it.trim().toIntOrNull() }.filter{it in 0..100}
}
