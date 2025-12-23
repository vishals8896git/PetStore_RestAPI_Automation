package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;


public class DataProviders {
	
	@DataProvider(name="Data")
	public String[][] getAllData() throws IOException
	{
		String path= System.getProperty("user.dir")+"//testData//RestAssuredDDT.xlsx"; //path of EXCEL file
		
		XLUtility xlutil= new XLUtility(path); //obj of excel utility
		
		int totalrows= xlutil.getRowCount("Sheet1");
		int totalcols= xlutil.getCellCount("Sheet1", 1);
		
		String apiData[][]= new String[totalrows][totalcols];  //created 2D array
		
		for(int i=1; i<=totalrows;i++) 
		{
			for(int j=0; j<totalcols;j++) 
			{
				apiData[i-1][j]= xlutil.getCellData("Sheet1", i, j);
			}
		}
		
		return apiData;
	}
	
	@DataProvider(name="UserNames")
	public String[] getUserNames() throws IOException
	{
		String path= System.getProperty("user.dir")+"//testData//RestAssuredDDT.xlsx"; //path of EXCEL file
		
		XLUtility xlutil= new XLUtility(path); //obj of excel utility
		int totalrows= xlutil.getRowCount("Sheet1");
		
		String apiData[]= new String [totalrows];
		
		for(int i=1; i<=totalrows; i++)
		{
			apiData[i-1]= xlutil.getCellData("Sheet1", i, 1);
		}
		
		return apiData;
	}

}
