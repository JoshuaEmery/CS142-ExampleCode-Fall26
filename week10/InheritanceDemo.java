
public class InheritanceDemo {
	
	static class Class1{
		public void methodOne() {
			System.out.println("Class 1 - Method 1");
		}
		public void methodTwo() {
			System.out.println("Class 1 - Method 2");
		}
	}
	
	//I can create a new class and inherit everything from class1
	//extends
	//Class2 is going to be a Class1
	static class Class2 extends Class1{
		
		public void class2Method() {
			System.out.println("This method is new to class 2");
		}
		
		//Lets assume that methodTwo needs to be different for class2
		//Now when I call class2.methodTwo I stop here and do not go to
		//the parent class
		@Override
		public void methodTwo() {
			System.out.println("Class 2 - Method 2");
			//If you need to call a parent class method from a child you can do it
			//with super. Calling method two in the parent class
			super.methodTwo();
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("-----Class One-----");
		Class1 class1 = new Class1();
		class1.methodOne();
		class1.methodTwo();
		System.out.println("-----Class Two-----");
		Class2 class2 = new Class2();
		class2.methodOne();
		class2.methodTwo();
		class2.class2Method();
		
	}

}
