package Array;

import java.util.LinkedList;
import java.util.Iterator;

public class LinkListEx 
{

		public static void main(String[] args) 
		{
			LinkedList<String> list = new LinkedList<String>();
			list.add("John");
			list.add("Ram");
			list.add("Aryan");
			list.add(null);
			list.add(null);
			list.add("John");
			
			list.remove("Ram");
			
			Iterator itr = list.iterator();
			while(itr.hasNext() ) 
			{
				System.out.println(itr.next());
			}
		}

}

