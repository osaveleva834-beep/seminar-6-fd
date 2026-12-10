package seminar.task04

data class CartLine(val name: String, val unitPrice: Int, val quantity: Int)
data class Receipt(val totalItems: Int, val totalCost: Long)

fun receipt(lines: List<CartLine>): Receipt {
    val ir = Receipt(totalItems = 0, totalCost = 0L)
    return lines.fold(initial = ir){acc, line -> Receipt(totalItems = acc.totalItems + line.quantity, totalCost = (acc.totalCost+(line.unitPrice.toLong()*line.quantity))) }
}
