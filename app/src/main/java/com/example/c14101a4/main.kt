package com.example.c14101a4

import java.util.Locale

class Student(
    val name: String,
    val program: String,
    val isHybrid: Boolean
)

class User(
    val username: String,
    val isPublic: Boolean,
    val followers: Int,
){
    fun showProfile() {
        println("Username: $username")
        println("Public Profile: $isPublic")
        println("Followers: $followers")
    }
}

// CHALLENGE 4 SESSION 4
class Book(
    val title: String,
    val author: String,
    val year: Int
) {
    fun bookInfo() {
        println("Title: $title")
        println("Author: $author")
        println("Year: $year")
    }
}

// CHALLENGE 5 SESSION 4
class Employee(
    val name: String,
    val position: String,
    val salary: Double
) {
    fun printSummary() {
        println("Name: $name")
        println("Position: $position")
        println("Salary: $$salary")
    }
}

fun main() {
    // CHALLENGE 1 SESSION 4
    println("\n========= CHALLENGE 1 ==========")
    val originalPrice = 100.0
    val discountPercentage = 20.0
    calculateDiscount(originalPrice, discountPercentage)

    println("\n========= LAMBDA EXAMPLE ==========")
    // BASIC LAMBDA EXAMPLE
    val sayHi = { println("Hi!")}
    sayHi()
    sayHi()

    // LAMBDA WITH PARAMETER EXAMPLE
    val greet = { name: String -> println("Hello $name!")}
    greet("Jay")
    greet("Lyn")

    // LAMBDA THAT RETURNS A VALUE EXAMPLE
    val multiply = { number1: Int, number2:Int -> number1*number2 }
    println(multiply(5,4))

    // CHALLENGE 2 SESSION 4
    println("\n========= CHALLENGE 2 ==========")

    // 1. Prints "welcome"
    val printWelcome = { println("Welcome") }
    printWelcome()

    // 2. Receives a city name and prints it
    val printCity = { city: String -> println(city) }
    printCity("Tokyo")

    // 3. Adds two integers
    val addIntegers = { a: Int, b: Int -> a + b }
    val sum = addIntegers(15, 25)
    println("Sum: $sum")

    // CHALLENGE 3 SESSION 4
    println("\n========= CHALLENGE 3 ==========")

    val isEven = { number: Int -> number % 2 == 0 }

    val result1 = isEven(4)
    val result2 = isEven(9)

    println("Is 4 even? $result1")
    println("Is 9 even? $result2")

    println("\n========= CLASSES AND OBJECTS ==========")
    // CLASSES AND OBJECTS
    val student1 = Student( name="Jay", program = "MDI2", isHybrid = true)
    val student2 = Student( name="Lyn", program = "MDI2", isHybrid = true)

    println("\n========= STUDENT 1 ==========")
    println("Name: ${student1.name}")
    println("Program: ${student1.program}")
    println("Is a hybrid student? ${student1.isHybrid}")
    println("\n========= STUDENT 2 ==========")
    println("Name: ${student2.name}")
    println("Program: ${student2.program}")
    println("Is a hybrid student? ${student2.isHybrid}")

    println("\n========= CLASSES AND OBJECTS W/ FUNCTIONS ==========")
    // CLASSES AND OBJECTS W/ FUNCTIONS
    val user1 = User( username = "@ana_dev", isPublic = true, followers = 123)
    println("\n==========USER 1============")
    user1.showProfile()

    // CHALLENGE 4 SESSION 4
    println("\n========= CHALLENGE 4 ==========")
    val book1 = Book(title = "Green Eggs and Ham", author = "Dr. Seuss", year = 1960)
    book1.bookInfo()

    // CHALLENGE 5 SESSION 4
    println("\n========= CHALLENGE 5 ==========")
    val employee1 = Employee(name = "Alice", position = "Software Engineer", salary = 85000.00)
    val employee2 = Employee(name = "Bob", position = "Product Manager", salary = 95000.00)

    println("\n========== EMPLOYEE 1 ==========")
    employee1.printSummary()

    println("\n========== EMPLOYEE 2 ==========")
    employee2.printSummary()

    // NULLABILITY EXAMPLE
    println("\n========= NULLABILITY ==========")
    var middleName: String? = null
    println(middleName)

    var nickname: String? = null
    println(nickname?.length)
    // ELVIS OPERATOR EXAMPLE
    val displayName = nickname ?: "No nickname"
    println(displayName)

    // CHALLENGE 6 SESSION 4
    println("\n========= CHALLENGE 6 ==========")
    var gpa: Double? = null
    // SAFE PRINTING
    println("Middle name: ${middleName ?: "No middle name"}")
    println("GPA: ${gpa ?: "No GPA recorded"}")

    // CHALLENGE 7 SESSION 4
    println("\n========= CHALLENGE 7 ==========")
    var favoriteStreamingApp: String? = "YouTube"

    if (favoriteStreamingApp == null) {
        println("No streaming membership")
    } else {
        println(favoriteStreamingApp)
    }
    // ==========Different example for challenge 7========
   // val favStreamingApp: String? = "HBO"
    // val streamingApp = favStreamingApp ?: "No streaming membership"
   // println(streamingApp)

}


// CHALLENGE 1 SESSION 4
fun calculateDiscount(originalPrice: Double, discountPercentage: Double): String {
    val finalPrice = originalPrice * (1 - discountPercentage / 100.0)
    val formattedFinalPrice = String.format(Locale.US, "%.2f", finalPrice)
    println("Original price: $$originalPrice")
    println("Discount percentage: $discountPercentage%")
    println("Final price: $$formattedFinalPrice")
    return formattedFinalPrice
}