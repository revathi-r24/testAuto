package selenium;

public class ExcelMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String filepath = "C:\\Users\\HP\\eclipse-workspace\\selenium\\src\\main\\resources\\worksheet1.xlsx";
		String sheetName = "Sheet1";
		
		int rowNumber = 1;
		int columnNumber = 2;
		String userName = ExcelUtility.readExcelCell(filepath, sheetName, rowNumber, columnNumber);
		System.out.println("User name "+userName);
		
		rowNumber=1;
		columnNumber=3;
		String password = ExcelUtility.readExcelCell(filepath, sheetName, rowNumber, columnNumber);
		System.out.println("Password " +password);
		
		
		
	
		

	}

}
