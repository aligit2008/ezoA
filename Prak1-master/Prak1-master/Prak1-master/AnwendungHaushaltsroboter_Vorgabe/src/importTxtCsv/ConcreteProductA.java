package importTxtCsv;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteProductA extends Product {

	
	BufferedReader ein;
	
	@Override
	public String[] leseAusDatei() throws IOException {
		
		// TODO Auto-generated method stub
	   ein = new BufferedReader(new FileReader("test.txt"));
	   
	   String[] erzeile = new String[5];
	   String zeile = ein.readLine();
	   int i = 0;
	   
	   while(i <  erzeile.length) {
		   erzeile[i] = zeile;
		   zeile = ein.readLine();
		   i++;
		   
	   }
	
		return erzeile;
		
		
	}

	@Override
	public void schlissedatei() throws IOException {
		// TODO Auto-generated method stub
		ein.close();
	}

}
