public class ClassA 
{
    public String helloName(String name)
    {
       return "Welcome"+name+"!";
    }
    public static void main(String[] args)
    {
        ClassA aobj=new ClassA();
        String result=aobj.helloName(" Basha");
        System.out.println(result);
    }
    
}
