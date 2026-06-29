package com.java8;

//@FunctionalInterface

// interface Java8Ex {
//	public void setData(int a, int b);
////	public void getData();
//
//}
// multitherading with lamda 
class Test {
	public static void main(String[] abc) {

		Runnable ex = () -> {
			for (int a = 1; a <= 10; a++) {
				System.out.println("run " + a);
			}
		};

		Thread t = new Thread(ex);
		t.start();

		for (int a = 1; a <= 10; a++) {
			System.out.println("main " + a);
		}

	}
}

// functional and lamda 
// SAM -> 
// default , static -> 1.8
// 1.9 private 
// Anonymous function -> funI
// name less , without return type , no need access modifier
// java 8 -> reducing code
