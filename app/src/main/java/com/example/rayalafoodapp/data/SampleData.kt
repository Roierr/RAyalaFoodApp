package com.example.rayalafoodapp.data

object SampleData {
    val categories = listOf(
        Category(1, "Fast Food", "https://static.vecteezy.com/system/resources/previews/019/607/567/original/fast-food-vector-clipart-design-graphic-clipart-design-free-png.png"),
        Category(2, "Chinese", "https://www.freepnglogos.com/uploads/rice-png/chinese-rice-and-chopsticks-best-web-clipart-18.png"),
        Category(3, "Italian", "https://www.freepnglogos.com/uploads/pizza-png/pizza-slice-transparent-pizza-slice-images-18.png"),
        Category(4, "Desserts", "https://dairyqueen.com.mx/wp-content/uploads/2022/11/Clasicos-MH.webp"),
        Category(5, "Healthy", "https://freshsalads.com.mx/wp-content/uploads/2023/01/chica-min.png")
    )

    val restaurants = listOf(
        Restaurant(1, "Burger King", "https://www.freepnglogos.com/uploads/picture-logo-png/burger-king-fast-food-picture-logo-7.png"),
        Restaurant(2, "McDonald's", "https://www.freepnglogos.com/uploads/mcdonalds-png-logo/mcdonalds-png-logo-picture-3.png"),
        Restaurant(3, "KFC", "https://www.freepnglogos.com/uploads/kfc-png-logo/worldfest-kfc-png-logo-6.png"),
        Restaurant(4, "Pizza Hut", "https://www.freepnglogos.com/uploads/applebees-png-logo/pizza-hut-applebees-png-logo-22.png"),
        Restaurant(5, "Panda Express", "https://logos-world.net/wp-content/uploads/2022/02/Panda-Express-Logo-1983.png"),
        Restaurant(7, "Starbucks", "https://www.freepnglogos.com/uploads/starbucks-coffe-logo-hd-image-15.png")
    )

    val foods = listOf(
        Food(1, "Big Mac", "https://www.freepnglogos.com/uploads/burger-png/download-hamburger-burger-png-image-png-image-pngimg-32.png", 4.5, 7.99),
        Food(2, "French Fries", "https://www.freepnglogos.com/uploads/fries-png/fries-burger-king-11.png", 4.0, 2.99),
        Food(3, "California Roll", "https://file.adomicil.io/sushiroll.adomicil.io/_files/images/product/2californiarollespecialsalmon-077929571120967.png", 4.7, 9.50),
        Food(4, "Pizza margarita", "https://pizzapub.com.mx/cdn/shop/products/pizza-margarita_720x.png?v=1620837435", 4.4, 11.00),
        Food(5, "Pollo frito", "https://www.freepnglogos.com/uploads/fried-chicken-png/home-texas-chicken-fried-chicken-oman-26.png", 4.3, 8.75),
        Food(6, "Pastel de Chocolate", "https://purepng.com/public/uploads/large/purepng.com-cake-piecefood-chocolate-slice-cake-sweet-tasty-piece-eat-delicious-941524616617lsdsd.png", 4.8, 5.50)
    )
}
