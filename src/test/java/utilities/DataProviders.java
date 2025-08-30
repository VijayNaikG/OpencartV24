package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;





public class DataProviders 
{
	// DataProviders 1
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException
	{
		String path= ".\\testData\\LoginTestingData.xlsx";// taking xl file from test data
		
		ExcelUtility xlutil = new ExcelUtility(path);//creating an objrct for xlutility
		
		int totalrows=xlutil.getRowCount("Sheet1");
		int totalColums=xlutil.getCellCount("Sheet1", 1);
		
		String loginData [][]= new String[totalrows][totalColums];//created two dimension arry which stored the row and col count
		
		for(int i=1;i<=totalrows;i++)
		{
			for(int j=0;j < totalColums;j++)
			{
				loginData[i-1][j]=xlutil.getCellData("Sheet1", i, j)	;		
		    }
		}
		return loginData;
	}

}
