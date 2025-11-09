package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import importTxtCsv.ConcreteCreatorA;
import importTxtCsv.ConcreteCreatorB;
import importTxtCsv.Creator;
import importTxtCsv.Product;

public class HaushaltsroboterModel {

	
	
	private Haushaltsroboter haushaltsroboter;

	public Haushaltsroboter getHaushaltsroboter() {
		return haushaltsroboter;
	}

	public void setHaushaltsroboter(Haushaltsroboter haushaltsroboter) {
		this.haushaltsroboter = haushaltsroboter;
	}
	
	
	
	
	
	/*
	 public void leseAusDatei(String typ) throws IOException{
		 
		 
		 
			BufferedReader ein = new BufferedReader(new FileReader("Haushaltsroboter.csv"));
  			String[] zeile = ein.readLine().split(";");
  			this.haushaltsroboter = new Haushaltsroboter(zeile[0], 
  				Float.parseFloat(zeile[1]), 
  				zeile[2], 
  				zeile[3], 
  				zeile[4].split("_"));
  				ein.close();
		 
	 }
	 
	 */
	
	
	public void leseAusCsvDatei() throws IOException{
		
		Creator c1 = new ConcreteCreatorB();
		Product p1 = c1.factoryMethod();
		String[] zeile = p1.leseAusDatei();
		this.haushaltsroboter = new Haushaltsroboter(zeile[0], 
  				Float.parseFloat(zeile[1]), 
  				zeile[2], 
  				zeile[3], 
  				zeile[4].split("_"));
  		
		p1.schlissedatei();
		
	}
	
	
	public void leseAusTxtDatei() throws IOException{
		
		Creator c1 = new ConcreteCreatorA();
		Product p1 = c1.factoryMethod();
		String[] zeile = p1.leseAusDatei();
		this.haushaltsroboter = new Haushaltsroboter(zeile[0], 
  				Float.parseFloat(zeile[1]), 
  				zeile[2], 
  				zeile[3], 
  				zeile[4].split("_"));
  		
		p1.schlissedatei();
		
	}
	
	
	
	 
	public void schreibeHaushaltsroboterInCsvDatei() throws IOException {
		 
		 
		 
		 BufferedWriter aus 
			= new BufferedWriter(new FileWriter("HaushaltsroboterAusgabe.csv", true));
		aus.write(haushaltsroboter.gibHaushaltsroboterZurueck(';'));
		aus.close();
		 
		 
		 
		 
	 }
	
	
	
	
	
}
