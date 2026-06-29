package collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Hasshmap {
	

	public static void main(String[] args) {
		HashMap<Integer,String>entries=new HashMap<>();
		entries.put(11, "pavan");
		entries.put(92, "chandu");
		entries.put(37, "jangam");
		entries.put(84, "sai");
		entries.put(51, "sree");
		entries.put(63, "ram");
		for(int i:entries.keySet()) {
			System.out.println(entries.get(i));
			
		}
		
		


		Set<Entry<Integer, String>> entry= entries.entrySet();
		for(Entry<Integer, String> i :entry) {
			System.out.println(i.getKey()+""+i.getValue());
			
		}
	}

}
