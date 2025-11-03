public class Hello implements Greeting
{
    public static void sayHello()
    {
        System.out.println("Hello");
    }// end sayHello
}// end Hello

public class Main
{
    public static void main(String [] args)
    {
        Greeting greeting = new Hello();
        greeting.sayHello();
    }//end main
}// end testing Main