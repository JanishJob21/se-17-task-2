package logging;

import java.util.logging.Logger;

public class inventorydebug {
	private static final java.util.logging.Logger l  = Logger.getLogger(ex1.class.getName()); 
	public static void main(String[] args) {
		int stock =10;
		int sold = 3;
		l.info("initial stock:"+stock);
		stock =stock-sold;
		l.info("update stock:"+stock);
		
	}

}
