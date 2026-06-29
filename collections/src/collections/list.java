package collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
class mycomparator implements Comparator<String>{

	@Override
	public int compare(String o1, String o2) {
		
		return o1.length()-o2.length();
		
	}
	
}
public class list {


public static void main(String[] args) {
//		List<Integer>list=new ArrayList<>();
//list.add(1);
//list.add(4);
//list.add(3);
//list.add(2);
//list.add(20);
//System.out.println(list);
//list.sort( new mycomparator());
	//
	//list.sort((o1,o2)->o1.length()-o2.length());
//System.out.println(list);
List<String>list1=new ArrayList<>();
list1.add("banana");
list1.add("apple");
list1.add("grapes");
list1.add("pineapple");
list1.add("gp");
list1.sort(new mycomparator());
System.out.println(list1);
	}

}
