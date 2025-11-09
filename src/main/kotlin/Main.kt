package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Enter your name:  ")
    val name = readLine() ?: " "
    println(" Enter your favorite color: ")
    val color = readLine() ?: " "
    println(" Hello $name! I see your favorite color is $color.")
    println("****************************************************")


    println("Enter your age:  ")
    val input = readLine() ?:"0"
    val age = input.toInt()
    val futureAge = age + 10
    println("In 10 years, you will be $futureAge years old " )
    println("****************************************************")

    print("Enter a number: ")
    val input1 = readLine() ?: "0"
    val number = input.toInt()

    if (number % 2 == 0) {
        println("The number $number is Even.")
    } else {
        println("The number $number is Odd.")
    }
    println("****************************************************")
    print("Enter a number: ")
    val input2 = readLine() ?: "0"
    val num = input.toInt()

    if (number % 2 == 0) {
        println("The number $num is Even.")
    } else {
        println("The number $num is Odd.")
    }
    println("****************************************************")
    print("Enter a word: ")
    val text = readLine() ?: ""
    val reversed = text.reversed()
    println(reversed)
    // hello
}
