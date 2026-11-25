//Square is going to be our base class
public class Square {
	//fields
	private double length;
	
	//constructor initializes the fields
	public Square(double length) {
		this.length = length;
	}

	public double getLength() {
		return length;
	}

	public void setLength(double length) {
		this.length = length;
	}
	
	//lets calculate the area
	public double area() {
		return this.length * this.length;
	}
	
	public double perimeter() {
		return this.length * 4;
	}
	//overriding toString method.
	//Java has a base class for everything automatically called object
	//Every class you make automatically inherits from object 
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		
		return "Square [ length: " + length + " ]"; 
		//This would call Object.ToString()
		//The default toString() prints out ClassName@locationinmemory
		//return super.toString();
	}
	

	
	
	
}
