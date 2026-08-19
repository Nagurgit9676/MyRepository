public class ClassM
{
public String makeAbba(String a,String b)
{
return a+b+b+a;
}
public static void main(String[] args)
{
ClassM mobj=new ClassM();
String result=mobj.makeAbba("Hi","Bye");
System.out.println(result);
}
}