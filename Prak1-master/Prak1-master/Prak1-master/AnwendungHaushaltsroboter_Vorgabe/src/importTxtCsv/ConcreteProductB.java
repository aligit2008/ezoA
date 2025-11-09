package importTxtCsv;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

//csv
public class ConcreteProductB extends Product{

	
	BufferedReader ein ;
	
	@Override
	public String[] leseAusDatei() throws IOException {
		// TODO Auto-generated method stub
	
		ein = new BufferedReader(new FileReader("Haushaltsroboter.csv"));
		String[] zeile = ein.readLine().split(";");
		return zeile;
	}

	@Override
	public void schlissedatei() throws IOException {
		// TODO Auto-generated method stub
		ein.close();
	}

}
