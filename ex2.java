package logging;

public class ex2 {

    public static void main(String[] args) {
    	try {
    		throw new IllegalArgumentException();
    	}catch(RuntimeException e) {
    		System.out.println("Runtime");

}
    }

}