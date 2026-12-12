import java.util.Scanner
fun main()
{
    var user = Scanner(System.`in`)
    print("Enter a 1 number:-")
    var n1 = user.nextInt()
    print("Enter 2 number:-")
    var n2 = user.nextInt()

    var divisor = n1 / n2
    var reminder = n1 % n2

    print("Your quotient is $divisor and reminder is $reminder")
}
