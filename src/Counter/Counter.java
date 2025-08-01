package Counter;

public class Counter implements Runnable{

	private int value;
	private int endValue;
	private boolean reverse;
	
	public Counter(int initValue, int endValue, boolean reverse) {
		this.value = initValue;
		this.endValue = endValue;
		this.reverse = reverse;
	}
	
	private int tick() {
		if (this.reverse) {
			this.value--;
		}
		else {
			this.value++;
		}
		return this.value;
	}
	
	@Override
	public void run() {
		while(this.value != this.endValue) {
			System.out.println(this.tick());
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	}
	
}

