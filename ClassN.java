public class ClassN 
{
    static void meth1()
    {
        System.out.println(10);
    }
    final int meth1(int i)
    {
        System.out.println(20);
        return i;
    }
    static final private void meth1(String s)
    {
        System.out.println(30);
    }
    String meth1(int i,String s)
    {
        System.out.println(40);
        return s;
    }
    static protected void meth1(String s,int i)
    {
        System.out.println(50);
    }
    StringBuffer meth1(StringBuffer sb)
    {
        System.out.println(60);
        return sb;
    }
    private void meth1(byte b)
    {
        System.out.println(70);
    }
    public static void main(String[] args)
    {
        ClassN aobj=new ClassN();
        aobj.meth1();
        aobj.meth1(100);
        aobj.meth1("Java");
        aobj.meth1(100,"Java");
        aobj.meth1("Java",100);
        aobj.meth1(new StringBuffer("Java"));
        aobj.meth1((byte)5);
        main();
        main("Java is awesome");
    }
    public static void main()
    {
        System.out.println("1st main() method");
    }
    public static void main(String s)
    {
        System.out.println("2nd main() method");
    }
    ClassN()
    {
        this(100);
        System.out.println("ClassA default constructor");
    }
    ClassN(int x)
    {
        super();
        System.out.println("ClassN parameterized constructor :"+x);
    }  
}
