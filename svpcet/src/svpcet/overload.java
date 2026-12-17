package svpcet;

public class overload {
	static void dog() {
		System.out.println("hi");
	}
	static void dog(int a,int b) {
		System.out.println("hello");
	}
	static void dog(int d,float c) {
		System.out.println("bye");
	}
	public static void main(String[] args) {
		dog();
		dog(40, 50);
		dog(50, 60f);
	}

}
