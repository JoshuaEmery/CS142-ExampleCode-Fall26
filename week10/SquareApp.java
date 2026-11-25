
public class SquareApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Create a sqaure
		Square sq = new Square(5);
		System.out.println(sq);
		System.out.println(sq.area());
		System.out.println(sq.perimeter());
		Rectangle rect = new Rectangle(5, 10);
		System.out.println(rect);
		System.out.println(rect.area());
		System.out.println(rect.perimeter());
		Box box = new Box(5, 10, 2);
		System.out.println(box);
		System.out.println(box.area());
		System.out.println(box.perimeter());
		System.out.println(box.volume());
		
		//lets say that we wanted to make a collection of these shapes
		//When you create an array that array has to all be the same time
		//If I make an array of Sqaure I can add boxes and rectangles as well
		//Box and Rectangle are both Squares
		Square[] shapes = new Square[3];
		shapes[0] = sq;
		shapes[1] = rect;
		shapes[2] = box;
		
		//Polymorphism - Many forms - We can customize behavior of child classes from the
		//class we inherited from.
		System.out.println("-----Calling Display square-----");
		displaySquare(sq);
		displaySquare(rect);
		displaySquare(box);
		
		

	}
	//This function takes in a square, Rect and Box ARE squares. I can call this function
	//and pass it any of those classes
	static void displaySquare(Square square) {
		System.out.println(square);
		System.out.println("The length is: " + square.getLength());
		//check to see if a square is a box or rectangle
		//Box IS A RECTANGLE and RECTANGLE IS A SQUARE
		if(square instanceof Box) {
			//Inside of here I know that square is a box
			//What we normally have to do here is a cast
			Box box = (Box)square;
			System.out.println("The volume is: " + box.volume());
			System.out.println("The height is: " + box.getHeight());
		}
		if(square instanceof Rectangle) {
			Rectangle rectangle = (Rectangle)square;
			System.out.println("The width is: " + rectangle.getWidth());
		}

	}

}

