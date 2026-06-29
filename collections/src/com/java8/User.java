package com.java8;

public class User {

	public static void main(String[] args) {
		Result r = new Result();
		Studnet s = new Studnet(r);
		Teacher t = new Teacher(r);

		Thread t1= new Thread(t);
		Thread t2= new Thread(s);
		
		t1.start();
		t2.start();
	}

}
class Result{
	int result;
	boolean status=false;
	

	public synchronized void setResult(int result) {
		this.result = result;
		
		while(status) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		status=true;
		notify();
		
		System.out.println("Ter : "+result);
		
	}
	
	public synchronized int getResult() {
		System.out.println("stu : "+result);
		while(!status) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		status=false;
		notify();
		
		return result;
	}
}
class Studnet implements Runnable{
	Result r;
	public Studnet(Result r) {
		this.r=r;
	}

	@Override
	public void run() {
		while(true) {
			try {
				Thread.sleep(400);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			r.getResult();
		}
	}
	
}
class Teacher implements Runnable{
	Result r;
	int n=0;
	public Teacher(Result r) {
		this.r=r;
	}

	@Override
	public void run() {
		while(true) {
			try {
				Thread.sleep(400);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			r.setResult(n++);
		}
	}
	
}