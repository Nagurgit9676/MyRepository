import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.TreeSet;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.Vector;
import java.util.Enumeration;
import java.util.ListIterator;

public class ClassV
{
    void meth1()
    {
       System.out.println("\nImplementing Map Interafce");

      // HashMap<Object,Object> map=new HashMap<Object,Object>();
  
       LinkedHashMap<Object,Object> map=new LinkedHashMap<Object,Object>();

      map.put(101,"Java");//insertion order is
      map.put("Java","Java");//Hetrogeneous data 
      map.put(null,null);//null values are
      map.put(104,"Spring");//duplicate elements
      map.put("HTML",1000);//It is avialble in
      map.put(106,true);//default capacity
      map.put("Oracle",2000);//it's size increases by
      map.put(102,"CSS");//it is 

     System.out.println(map);

     System.out.println("\nget():"+map.get(102));
     map.put(102,"AWS");
     System.out.println(map);
     System.out.println("\nget():"+map.get(102));
    
     System.out.println("\nReteriving Both keys");

     ArrayList<Object> al=new ArrayList<Object>(map.keySet());
     System.out.println("al :"+al);

     HashSet<Object> hs=new HashSet<Object>(map.keySet());
     System.out.println("hs :"+hs);

     //TreeSet<Object> ts=new TreeSet<Object>(map.keySet());
     // System.out.println("ts :"+ts);

     System.out.println("\nReteriving the Both key-value pairs");
     for(Object o:al)
        System.out.println(o+" "+map.get(0));

     System.out.println("\nreteriving the Both key-value pairs by using Entry interface");
     LinkedList<Object> ll=new LinkedList<Object>(map.entrySet());
     Iterator<Object> i=ll.iterator();
     while(i.hasNext())
     {
       //System.out.println(i.next());
       Entry e=(Entry)i.next();
       System.out.println(e.getKey()+" "+e.getValue());
     }
   }
    void meth2()
    {
      System.out.println("\nImplementing TreeMap");
      TreeMap<Object,Object> tm=new TreeMap<Object,Object>();

      tm.put(101,"Java");//insertion order is 
      tm.put(107,"Java");//Hetrogeneous data
      tm.put(108,null);//Null values are
      tm.put(104,"spring");//duplicate elements 
      tm.put(103,1000);//It is avilable from
      tm.put(106,true);//Its default capacity is
      tm.put(105,2000);//its size increases by
      tm.put(102,"Css");//It is 

      System.out.println(tm);

     Vector<Object> v=new Vector<Object>(tm.entrySet());
     Enumeration<Object> e=v.elements();
     while(e.hasMoreElements())
     {
       Entry e1=(Entry)e.nextElement();
     System.out.println(e1.getKey()+" "+e1.getValue());
      }
      System.out.println("-----");

     ListIterator<Object> li=v.listIterator(v.size());
     while(li.hasPrevious())
     {
       Entry e2=(Entry)li.previous();
      System.out.println(e2.getKey()+" "+e2.getValue());
     }
   }

   public static void main(String[] args)
   {
     ClassV vobj=new ClassV();
     vobj.meth1();
     vobj.meth2();
   }
}
 
      
 