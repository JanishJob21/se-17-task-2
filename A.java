package compositionpattern;



public class A {
	public void display() {
		System.out.println("hello from A");
	}
	public static void main(String[] args) {
		c d = new c();
		d.show();
		
	}
	
}
class B {
	A a =new A();
	public void show() {
		a.display();
		System.out.println("heloow frm B");

	}

}
class c {
	B c = new B();
	public void show() {
		c.show();
		System.out.println("hello from c");

	}
	

}


	



