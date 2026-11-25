
public class Box extends Rectangle{
	//handle only the fields new to box
	private double height;

	public Box(double length, double width, double height) {
		super(length, width);
		this.height = height;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}
	//lets thing about volume
	//code re-use
	public double volume() {
		//we want l * w * h however the area method inside of 
		//rectangle already gives us l * w
		//volume can be thought of a area() * height
		return super.area() * height;
	}

	@Override
	public double area() {
		// TODO Auto-generated method stub
		/*
		 * 
		 */
		return 2 * (super.area() + this.getLength() * height + this.getWidth() * height);
	}

	@Override
	public double perimeter() {
		// TODO Auto-generated method stub
		return 4 * (this.getLength() + this.getWidth() + height);
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Box: [length: " + this.getLength() + "width: " + this.getWidth()  
		+ " height: " + this.getHeight() + " ]";
	}
	
	
	
	
	
}
