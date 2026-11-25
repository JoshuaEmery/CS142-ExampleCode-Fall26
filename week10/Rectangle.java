
public class Rectangle extends Square {

	private double width;
	
	public Rectangle(double length, double width) {
		//pass the length up to the Square constructor
		super(length);
		//handle the new fields
		this.width = width;
	}
	
	//getters and setters only for the new fields
	
	public double getWidth() {
		return width;
	}

	public void setWidth(double width) {
		this.width = width;
	}
	//This is polymorphism
	//We are customizing the behavior of a child class.
	@Override
	public double area() {
		//I cannot access the private field directly. I have to use the getter
		return this.getLength() * width;
	}

	@Override
	public double perimeter() {
		return 2 * this.getLength() + 2 * width;
	}

	@Override
	public String toString() {
		return "Rectangle [length: " + this.getLength() + " width: " + width + " ]";
	}
	
	
	
}
