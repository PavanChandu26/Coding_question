package collections;

import java.util.ArrayList;
import java.util.List;

class student{
		private  String studentname;
		public student(String studentname, double gpa) {
			super();
			this.studentname = studentname;
			this.gpa = gpa;
		}

		private double gpa;
	
		public String getStudentname() {
			return studentname;
		}
	
		public double getGpa() {
			return gpa;
		}
}
		
	public class EX_Comparator {

	public static void main(String[] args) {
	List<student>list=new ArrayList<>();
	list.add(new student ("pavan",9.8));
	list.add(new student ("chandu",9.5));
	list.add(new student ("anish",9.1));
	list.sort((a,b)->{
		if(b.getGpa()-a.getGpa()>0) {
			return 1;
		}
		else if(b.getGpa()-a.getGpa()<0){
			return -1;
			
		}
		else {
		return 0;
		}
	});
	for(student s:list) {
		System.out.println(s.getGpa()+" "+s.getStudentname());
	}
	
	

	}

}
