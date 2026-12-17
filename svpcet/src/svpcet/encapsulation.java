package svpcet;

public class encapsulation {
	private String name;;
	private int age;
	encapsulation(String name,int age){
		this.name=name;
		this.age=age;	
	}
	String getName(){
		return name;
	}
	int getAge(){
		return age;
	}

}
