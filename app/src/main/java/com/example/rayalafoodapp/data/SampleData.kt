package com.example.rayalafoodapp.data

object SampleData {
    val categories = listOf(
        Category(1, "Fast Food", "https://static.vecteezy.com/system/resources/previews/019/607/567/original/fast-food-vector-clipart-design-graphic-clipart-design-free-png.png"),
        Category(2, "Chinese", "https://www.kindpng.com/picc/m/659-6591711_box-chinese-food-png-transparent-png.png"),
        Category(3, "Italian", "https://png.pngtree.com/png-vector/20240817/ourmid/pngtree-pizza-illustration-on-a-transparent-background-png-image_13513797.png"),
        Category(4, "Desserts", "https://tse4.mm.bing.net/th/id/OIP.pWdZpSh0DNxJ0HzjZ9GZbgHaHa?r=0&rs=1&pid=ImgDetMain&o=7&rm=3"),
        Category(5, "Healthy", "https://tse1.mm.bing.net/th/id/OIP.D9Un3D8pdONcE7VC123lkwAAAA?r=0&rs=1&pid=ImgDetMain&o=7&rm=3")
    )

    val restaurants = listOf(
        Restaurant(1, "Burger King", "https://www.freepnglogos.com/uploads/picture-logo-png/burger-king-fast-food-picture-logo-7.png"),
        Restaurant(2, "McDonald's", "https://www.freepnglogos.com/uploads/mcdonalds-png-logo/mcdonalds-png-logo-picture-3.png"),
        Restaurant(3, "KFC", "https://www.freepnglogos.com/uploads/kfc-png-logo/worldfest-kfc-png-logo-6.png"),
        Restaurant(4, "Pizza Hut", "https://www.freepnglogos.com/uploads/applebees-png-logo/pizza-hut-applebees-png-logo-22.png"),
        Restaurant(5, "Panda Express", "https://logos-world.net/wp-content/uploads/2022/02/Panda-Express-Logo-1983.png"),
        Restaurant(6, "Subway", "https://www.freepnglogos.com/uploads/subway-png-logo/new-subway-png-logo-9.png"),
        Restaurant(7, "Starbucks", "https://www.freepnglogos.com/uploads/starbucks-coffe-logo-hd-image-15.png")
    )

    val foods = listOf(
        Food(1, "Big Mac", "https://www.freepnglogos.com/uploads/burger-png/download-hamburger-burger-png-image-png-image-pngimg-32.png", 4.5, 7.99),
        Food(2, "French Fries", "https://www.freepnglogos.com/uploads/fries-png/fries-burger-king-11.png", 4.0, 2.99),
        Food(3, "California Roll", "https://png.pngtree.com/png-clipart/20231020/original/pngtree-savoring-california-roll-perfection-transpreant-background-png-image_13388335.png", 4.7, 9.50),
        Food(4, "Pizza margarita", "https://png.pngtree.com/png-vector/20240810/ourlarge/pngtree-the-ultimate-margherita-pizza-experience-homemade-recipe-delicious-isolated-png-image_13440755.png", 4.4, 11.00),
        Food(5, "Pollo frito", "https://www.freepnglogos.com/uploads/fried-chicken-png/home-texas-chicken-fried-chicken-oman-26.png", 4.3, 8.75),
        Food(6, "tiramisu", "https://png.pngtree.com/png-vector/20240608/ourmid/pngtree-free-tiramisu-cake-collection-png-image_12639995.png", 4.8, 5.50)
    )
}
