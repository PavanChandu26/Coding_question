package collections;package collections;

import java.util.HashMap;

class students{
	private String name;
	private int id;
	
		 public  students(String name,int id) {
		 this.name=name;
		 
		 this.id=id;
		 
	
	 }
	 public String getName() {
		 return name;
	 }
	 public int getId() {
		 return id;
	 }
}

public class Hashmapexpery {

	public static void main(String[] args) {
		
		HashMap<students,String>map=new HashMap<>();
		students s1=new students("pavan",1);
		students s2=new students("chandu",2);
		students s3=new students("pavan",1);
		
		map.put(s1, "frontend");
		map.put(s2, "cloud");
		map.put(s3, "backend");
System.out.println(map.get(s3));
	}

}
