package Counter;

public class App {

	public static void main(String[] args) {
		Thread a = new Thread(new Counter(0, 5, false));
		Thread b = new Thread(new Counter(5, 0, true));

		a.start();
		b.start();
	}

}
