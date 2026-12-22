package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	public String toReadDataFromExcel(String sheetname,int rowno,int cellno) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/pentagonTestScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		DataFormatter df=new DataFormatter();
		String data = df.formatCellValue(wb.getSheet(sheetname).getRow(rowno).getCell(cellno));
		wb.close();
		return data;
	}

}
