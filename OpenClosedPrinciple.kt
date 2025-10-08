interface Discount {

    fun calculateDiscountedPrice(originalPrice: Double): Double
}

class SeasonalDiscount : Discount {

    override fun calculateDiscountedPrice(originalPrice: Double): Double {
        return originalPrice * 0.9 // 10% off
    }
}

class ClearanceDiscount : Discount {

    override fun calculateDiscountedPrice(originalPrice: Double): Double {
        return originalPrice * 0.5 // 50% off
    }
}

class Cart(private val discount: Discount) {

    fun calculateTotalPrice(items: List<Double>): Double {
        return items.sumOf { discount.calculateDiscountedPrice(it) }
    }
}
