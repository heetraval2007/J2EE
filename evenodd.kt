
import java.util.Scanner

fun main()
{
    var user = Scanner(System.`in`)

    print("Enter your number:- ")
    var n1 = user.nextInt()

    if (n1 % 2 == 0)
    {
        print("$n1 is even number")
    }
    else
    {
        print("$n1 is odd number")
    }
}
