public class Hello implements Greeting
{
    public void sayHello()
    {
        System.out.println("Hello");
    }// end sayHello
}// end Hello
class test
{
    public static void main(String [] args)
    {
        Greeting greeting = new Hello();
        greeting.sayHello();
    }//end main
}// end test