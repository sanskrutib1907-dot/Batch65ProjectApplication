class Greeting {

public void SayHello() {
	System.out.println("----Greeting----");
	}

public void add() {
	System.out.println("SayHello");
	}

public void SayGoodbye() {
	System.out.println("Goodbye");
	}

public static void main(String[] args) {
	Greeting g = new Greeting();
	g.SayHello();//method calling
	g.SayGoodbye();//method calling
	g.add();//method calling
	}

}

