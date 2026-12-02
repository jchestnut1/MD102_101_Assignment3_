package com.example.md102_101_assignment3

fun main () {
    val fruits = listOf("Mango", "Apple", "Strawberry", "Banana")

    println(fruits)
    println("First Fruit: ${fruits[0]}")
    println("Second Fruit: ${fruits[1]}")

    println("====== Set Example =========")
    val subjects = setOf("Kotlin", "Django", "Databases", "UX/UI", "Kotlin")
    println(subjects)

    println()
    val colors = setOf("Red", "Blue", "Green", "White", "Black")
    println(colors)
    print("Size: ${colors.size}")
    println()
    println()

    println()
    println("=========== Challenge 1 ================")

    val hobbies =
        setOf("working out", "watching football", "running", "PS5", "working out", "running")
    print(hobbies)
    print("Size: ${hobbies.size}")
    //A set can be useful in cases where you need to store or name a collection of unique, unordered data to possibly reference later within your code.

    println()
    println("============ Map Example ====================")

    val student = mapOf(
        "name" to "Jay",
        "school" to "SDGKU",
        "program" to "MD102"
    )

    println(student)
    println("Name: ${student["name"]}")
    println("Program: ${student["program"]}")

    println()
    println()
    println("=============== Challenge 2 ===================")

    val countries = mapOf(
        "France" to "Paris",
        "England" to "London",
        "USA" to "Washington DC",
        "Italy" to "Rome"
    )

    println(countries)
    println("Capital of France is: ${countries["France"]}")

    //Loop through the Map
    for ((country, capital) in countries) {
        println("$country -> $capital")
    }

    println()
    println("=============== Challenge 3 =================")

    val faveApps = listOf("Instagram", "Facebook", "Fidelity", "USAA", "Candy Crush")
    println(faveApps)
    println()

    val faveMovies = setOf("Avengers: End Game", "Lion King", "Mulan", "Mulan", "Bugs Life", "Antz")
    println(faveMovies)
    println()

    val aboutMe = mapOf(
        "Name" to "Jay",
        "Age" to "34",
        "City" to "Tampa",
        "Program" to "MD102"
    )
    println(aboutMe)


    println()
    println()
    println("\n================ Immutable List Example ====================")
    val cars = listOf("Honda", "Toyota", "Nissan", "Ford", "BMW")

    println(cars)
    println("First Car: ${cars[0]}")
    println("Second Car: ${cars[3]}")

    println()
    println("================ Challenge 5 ===================")
    val games = listOf("Madden", "NCAA", "MLB The Show", "Call of Duty", "GTA")

    for (game in games) {
        println(game)
    }
    println("First Game: ${games[0]}")
    println("Last Game: ${games[4]}")

    println()
    println("================= Mutable List Example =====================")
    val vegetables = mutableListOf("Peppers", "onions", "Carrots", "Garlic", "Celery")

    println("\n======original list========")
    println(vegetables)
    println()
    println("====== Add an Item =========")
    vegetables.add("cucumber")
    println(vegetables)
    println()
    println("========Remove a value ==========")
    vegetables.remove(element = "Carrots")
    println(vegetables)
    println()
    println("========= Update a Value ===========")
    vegetables[0] = "Celery"
    println(vegetables)
    println()

    println("=============== Challenge 5 =================")
    val groceries = mutableListOf("Chicken", "Flour", "Eggs", "Onions", "Noodles", "Soup")
    println(groceries)
    println()
    groceries.add("Milk")
    println(groceries)
    println()
    groceries.remove(element = "Onions")
    println(groceries)
    println()
    groceries[2] = "Tomatoes"
    println(groceries)
    println()
    println()
    sayHello()
    greetUser("Jay")
    addNumbers(3, 5)
    faveMovie("Avengers Endgame")
    val result = addNumbers(3, 5 )
    println(result)
    val product = multiplyNumbers(5, 15, 20)
    println(product)

}


 fun sayHello () {
        println("Hello from a basic function!")
    }


 fun greetUser(name: String){
        println("Hello, $name!")
    }




    fun addNumbers(number1: Int, number2: Int): Int {
        return number1 + number2


    }




    fun faveMovie (title: String) {
        println(title)
    }


fun multiplyNumbers (number1: Int, number2: Int, number3: Int): Int{
    return number1 * number2 * number3
}






