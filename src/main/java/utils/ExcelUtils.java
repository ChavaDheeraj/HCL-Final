package utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelUtils {

    static XSSFWorkbook workbook;

    static XSSFSheet sheet;

    public ExcelUtils(String excelPath,
                      String sheetName) {

        try {

            FileInputStream fis =
                    new FileInputStream(excelPath);

            workbook =
                    new XSSFWorkbook(fis);

            sheet =
                    workbook.getSheet(sheetName);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public int getRowCount() {

        return sheet.getPhysicalNumberOfRows();
    }

    public int getColCount() {

        return sheet.getRow(0)
                .getPhysicalNumberOfCells();
    }

    public String getCellData(int rowNum,
                              int colNum) {

        DataFormatter formatter =
                new DataFormatter();

        return formatter.formatCellValue(
                sheet.getRow(rowNum)
                        .getCell(colNum));
    }
}