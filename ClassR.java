public class ClassR
{
     ClassR()
     {
       System.out.println("daefult constructor");
     }
     {
       System.out.println("instance block");
     }
     static
     {
       System.out.println("static block");
     }
     ClassR(String s)
     {
      System.out.println(s);
     }
  public static void main(String[] args)
  {
    System.out.println("Start");
    new ClassR();
    new ClassR();
    new ClassR();
    new ClassR("Java is awesome");
  }
}