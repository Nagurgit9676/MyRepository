public class ClassB
 {
    public String extraEnd(String str)
    {
        String s=str.substring(str.length()-2);
        return s+s+s;
    }
    public static void main(String [] args)
    {
        ClassB boj=new ClassB();
        String result=boj.extraEnd("Nareshit");
        System.out.println(result);
    }
    
}
