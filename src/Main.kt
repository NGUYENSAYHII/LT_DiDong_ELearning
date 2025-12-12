fun main() {

    // Demo kế thừa
    println("=== Demo Inheritance ===")
    val a = Animal()
    val d = Dog()
    a.makeSound()
    d.makeSound()

    val repo = ProductRepository()

    while (true) {
        println("\n===== MENU =====")
        println("1. Thêm sản phẩm")
        println("2. Xem tất cả sản phẩm")
        println("3. Cập nhật giá sản phẩm")
        println("4. Xóa sản phẩm")
        println("5. Thoát")
        print("Chọn (1-5): ")

        when (readln()) {

            "1" -> {
                print("Nhập ID: "); val id = readln().toInt()
                print("Nhập tên: "); val name = readln()
                print("Nhập giá: "); val price = readln().toDouble()
                print("Nhập danh mục: "); val category = readln()

                repo.addProduct(Product(id, name, price, category))
            }

            "2" -> {
                println("\nDanh sách sản phẩm:")
                repo.viewAllProducts().forEach { println(it) }
            }

            "3" -> {
                print("Nhập ID cần cập nhật giá: ")
                val id = readln().toInt()
                print("Nhập giá mới: ")
                val price = readln().toDouble()
                repo.updateProductPrice(id, price)
            }

            "4" -> {
                print("Nhập ID sản phẩm cần xóa: ")
                val id = readln().toInt()
                repo.deleteProduct(id)
            }

            "5" -> {
                println("Thoát chương trình!")
                return
            }

            else -> println("❌ Lựa chọn không hợp lệ!")
        }
    }
}
