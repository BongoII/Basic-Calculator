// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
var num3:Double= 0.0;
    println("Enter your first number");
    val num1:Double=readLine()!!.toDouble();
    println("Enter your second number");
    val num2:Double=readLine()!!.toDouble();
    println("Enter your choice of arithetic given" +
            "\n1.Addition" +
            "\n2.Multiplication" +
            "\n3.Division" +
            "\n4.Subtraction");
    val UserChoice:Int=readLine()!!.toInt();
    if(UserChoice==1){
        num3= num1+num2;

    }
    else if(UserChoice==2){
 num3=num1*num2;
    }
    else if(UserChoice==3){
        num3=num1/num2;
    }
    else if(UserChoice==4){
        num3=num1-num2;
    }
    else {
        println("Your choice is not recognized");
    }
 println("Your result is $num3");

}