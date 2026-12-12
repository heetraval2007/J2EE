import java.util.Scanner
fun main()
{
    var user = Scanner(System.`in`)
    print("Enter 1 number:-")
    var n1 = user.nextInt()
    print("Enter 2 number:-")
    var n2 = user.nextInt()
    var n3 = 0

    println("Your 1 number is $n1 and 2 number is $n2")

    n3 = n1
    n1 = n2
    n2 = n3

    print("After sapping 1 number is $n1 and 2 number is $n2")

}