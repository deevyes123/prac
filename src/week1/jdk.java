package week1;

import java.util.Scanner;

public class jdk {

	public static void main(String[] args) {
//		System.out.println("Myname is dibesh sapkota");
//		Scanner scan = new Scanner(System.in);
//		System.out.println("Enter a radius");
//		int r = scan.nextInt();
//		int Area= (int) (2 * Math.pow(Math.PI, 2));
//		System.out.println("Area=" + r);
		Person per =new Person("Dibesh",29);
		per.display();
		
	}

}
class Person{
	String name;
	int age;
	Person(String name,int age) {
		this.age=age;
		this.name=name;
	}
	public void display() {
		System.out.println("Hello"+ name + "You are "+ age);
	}
}