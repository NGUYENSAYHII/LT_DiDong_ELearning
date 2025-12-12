class ProductRepository {

    private val products = mutableListOf<Product>()

    init {
        products.add(Product(101, "Tai nghe Bluetooth", 350000.0, "Điện tử"))
        products.add(Product(102, "Áo sơ mi trắng", 250000.0, "Thời trang"))
        products.add(Product(103, "Balo du lịch", 400000.0, "Phụ kiện"))
    }

    fun addProduct(product: Product) {
        products.add(product)
        println("✔ Đã thêm sản phẩm.")
    }

    fun viewAllProducts(): List<Product> {
        return products.sortedBy { it.price }
    }

    fun updateProductPrice(id: Int, newPrice: Double) {
        val p = products.find { it.id == id }
        if (p != null) {
            p.price = newPrice
            println("✔ Đã cập nhật giá.")
        } else println("❌ Không tìm thấy sản phẩm.")
    }

    fun deleteProduct(id: Int) {
        if (products.removeIf { it.id == id }) {
            println("✔ Đã xóa sản phẩm.")
        } else {
            println("❌ Không có sản phẩm cần xóa.")
        }
    }
}
