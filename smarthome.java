package compositionpattern;

public class smarthome {
	light l = new light();
	fan f = new fan();
	public void activatesmarthome() {
	System.out.println("smart home activated");
	l.turnon();
	f.start();

	}
	class light{
		public void turnon() {
		System.out.println("lights turn on");
	}
}
	class fan{
		public void start() {
		System.out.println("start the fan");
	}
}		
		
public static void main(String[] args) {
	smarthome g =new smarthome();
	g.activatesmarthome();
}
}

