package com.qa.utils;

//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.apache.poi.ss.util.CellRangeAddress;
//import org.testng.ITestContext;
//import org.testng.ITestListener;
//import org.testng.ITestResult;
//
//import java.io.FileOutputStream;
//import java.io.IOException;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//import java.util.ArrayList;
//import java.util.List;
//
//public class ExcelTestListener implements ITestListener {
//
//    private static class TestResult {
//        int id;
//        String moduleName;
//        String testName;
//        String status;
//        String timestamp;
//        String date;
//
//        public TestResult(int id, String moduleName, String testName, String status) {
//            this.id = id;
//            this.moduleName = moduleName;
//            this.testName = testName;
//            this.status = status;
//
//            LocalDateTime now = LocalDateTime.now();
//            this.timestamp = now.format(DateTimeFormatter.ofPattern("hh:mm:ss a"));
//            this.date = now.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy"));
//        }
//    }
//
//    private final List<TestResult> results = new ArrayList<>();
//    private int testId = 1;
//
//    @Override
//    public void onTestSuccess(ITestResult result) {
//        addTestResult(result, "PASS");
//    }
//
//    @Override
//    public void onTestFailure(ITestResult result) {
//        addTestResult(result, "FAIL");
//    }
//
//    @Override
//    public void onTestSkipped(ITestResult result) {
//        addTestResult(result, "SKIPPED");
//    }
//
//    private void addTestResult(ITestResult result, String status) {
//        String moduleName = result.getTestClass().getRealClass().getSimpleName();
//        String testName = result.getMethod().getMethodName();
//        results.add(new TestResult(testId++, moduleName, testName, status));
//    }
//
//    @Override
//    public void onFinish(ITestContext context) {
//        generateExcelReport("TestReport.xlsx");
//    }
//
//    private void generateExcelReport(String filePath) {
//        Workbook workbook = new XSSFWorkbook();
//        Sheet sheet = workbook.createSheet("Test Results");
//
//        // Styles
//        CellStyle headerStyle = workbook.createCellStyle();
//        Font headerFont = workbook.createFont();
//        headerFont.setBold(true);
//        headerFont.setColor(IndexedColors.WHITE.getIndex());
//        headerStyle.setFont(headerFont);
//        headerStyle.setFillForegroundColor(IndexedColors.BLUE.getIndex());
//        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//
//        CellStyle passStyle = workbook.createCellStyle();
//        passStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
//        passStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//
//        CellStyle failStyle = workbook.createCellStyle();
//        failStyle.setFillForegroundColor(IndexedColors.RED1.getIndex());
//        failStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//
//        CellStyle skipStyle = workbook.createCellStyle();
//        skipStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
//        skipStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//
//        CellStyle summaryStyle = workbook.createCellStyle();
//        Font boldFont = workbook.createFont();
//        boldFont.setBold(true);
//        summaryStyle.setFont(boldFont);
//        summaryStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
//        summaryStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
//
//        // 🎯 Heading
//        Row headingRow = sheet.createRow(0);
//        Cell headingCell = headingRow.createCell(0);
//        headingCell.setCellValue("Automation Test Summary");
//        CellStyle headingStyle = workbook.createCellStyle();
//        Font headingFont = workbook.createFont();
//        headingFont.setFontHeightInPoints((short) 14);
//        headingFont.setBold(true);
//        headingStyle.setFont(headingFont);
//        headingStyle.setAlignment(HorizontalAlignment.CENTER);
//        headingCell.setCellStyle(headingStyle);
//        sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 5)); // Merge A1:F1
//
//        // ✅ Summary Section
//        long passed = results.stream().filter(r -> r.status.equals("PASS")).count();
//        long failed = results.stream().filter(r -> r.status.equals("FAIL")).count();
//        long skipped = results.stream().filter(r -> r.status.equals("SKIPPED")).count();
//        long total = results.size();
//
//        String[] summaryLabels = {"Total Tests", "Passed", "Failed", "Skipped"};
//        long[] summaryValues = {total, passed, failed, skipped};
//
//        for (int i = 0; i < summaryLabels.length; i++) {
//            Row row = sheet.createRow(i + 2);
//            Cell labelCell = row.createCell(0);
//            labelCell.setCellValue(summaryLabels[i]);
//            labelCell.setCellStyle(summaryStyle);
//
//            Cell valueCell = row.createCell(1);
//            valueCell.setCellValue(summaryValues[i]);
//            valueCell.setCellStyle(summaryStyle);
//        }
//
//        // 🧾 Table Header
//        Row header = sheet.createRow(8);
//        String[] headers = {"Test ID", "Module Name", "Test Name", "Status", "Timestamp", "Date"};
//        for (int i = 0; i < headers.length; i++) {
//            Cell cell = header.createCell(i);
//            cell.setCellValue(headers[i]);
//            cell.setCellStyle(headerStyle);
//        }
//
//        // 🧪 Test Data
//        int rowNum = 9;
//        for (TestResult result : results) {
//            Row row = sheet.createRow(rowNum++);
//            row.createCell(0).setCellValue(result.id);
//            row.createCell(1).setCellValue(result.moduleName);
//            row.createCell(2).setCellValue(result.testName);
//
//            Cell statusCell = row.createCell(3);
//            statusCell.setCellValue(result.status);
//            switch (result.status) {
//                case "PASS":
//                    statusCell.setCellStyle(passStyle);
//                    break;
//                case "FAIL":
//                    statusCell.setCellStyle(failStyle);
//                    break;
//                case "SKIPPED":
//                    statusCell.setCellStyle(skipStyle);
//                    break;
//            }
//
//            row.createCell(4).setCellValue(result.timestamp);
//            row.createCell(5).setCellValue(result.date);
//        }
//
//        // Autosize columns
//        for (int i = 0; i < 6; i++) {
//            sheet.autoSizeColumn(i);
//        }
//
//        try (FileOutputStream outputStream = new FileOutputStream(filePath)) {
//            workbook.write(outputStream);
//            workbook.close();
//            System.out.println("✅ Excel test report created at: " + filePath);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//}





import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.*;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ExcelTestListener implements ITestListener {

    // Helper class to store individual test results
    private static class TestResult {
        int id;
        String moduleName;
        String testName;
        String testDescription;
        String status;
        String timestamp;
        String date;

        // Constructor assigns values and formats timestamp/date
        public TestResult(int id, String moduleName, String testName, String testDescription, String status) {
            this.id = id;
            this.moduleName = moduleName;
            this.testName = testName;
            this.testDescription = testDescription;
            this.status = status;

            LocalDateTime now = LocalDateTime.now();
            this.timestamp = now.format(DateTimeFormatter.ofPattern("hh:mm:ss a"));
            this.date = now.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy"));
        }
    }

    // List to collect all test results
    private final List<TestResult> results = new ArrayList<>();
    private int testId = 1; // auto-incremented test ID

    // Called when test passes
    @Override
    public void onTestSuccess(ITestResult result) {
        addTestResult(result, "PASS");
    }

    // Called when test fails
    @Override
    public void onTestFailure(ITestResult result) {
        addTestResult(result, "FAIL");
    }

    // Called when test is skipped
    @Override
    public void onTestSkipped(ITestResult result) {
        addTestResult(result, "SKIPPED");
    }

    // Method to add test result to our list
    private void addTestResult(ITestResult result, String status) {
        String moduleName = result.getTestClass().getRealClass().getSimpleName(); // Class name
        String testName = result.getMethod().getMethodName();                     // Test method name
        String description = result.getMethod().getDescription();                // @Test(description = "...")

        results.add(new TestResult(testId++, moduleName, testName, description, status));
    }

    // Called once after all tests are run
    @Override
    public void onFinish(ITestContext context) {
        generateExcelReport(); // Generate final Excel report
    }

    // Method to generate Excel report
    private void generateExcelReport() {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Test Results");

        // ----------- Style Definitions -----------

        // Header style
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Pass cell style
        CellStyle passStyle = workbook.createCellStyle();
        passStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
        passStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Fail cell style
        CellStyle failStyle = workbook.createCellStyle();
        failStyle.setFillForegroundColor(IndexedColors.RED1.getIndex());
        failStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        // Skipped cell style
        CellStyle skipStyle = workbook.createCellStyle();
        skipStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
        skipStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        int rowNum = 0;

        // ----------- Heading Section -----------

        // Main heading
        Row headingRow = sheet.createRow(rowNum++);
        Cell headingCell = headingRow.createCell(0);
        headingCell.setCellValue("Automation Test Summary");

        // Style for heading
        CellStyle headingStyle = workbook.createCellStyle();
        Font headingFont = workbook.createFont();
        headingFont.setBold(true);
        headingFont.setFontHeightInPoints((short) 16);
        headingStyle.setFont(headingFont);
        headingStyle.setAlignment(HorizontalAlignment.CENTER);
        headingCell.setCellStyle(headingStyle);

        // Merge cells to center heading across columns
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(0, 0, 0, 6));

        rowNum++; // Add empty row after heading

        // ----------- Summary Section -----------

        int total = results.size();
        long passed = results.stream().filter(r -> r.status.equals("PASS")).count();
        long failed = results.stream().filter(r -> r.status.equals("FAIL")).count();
        long skipped = results.stream().filter(r -> r.status.equals("SKIPPED")).count();

        // Total
        Row summaryRow = sheet.createRow(rowNum++);
        summaryRow.createCell(0).setCellValue("Total Tests");
        summaryRow.createCell(1).setCellValue(total);

        // Passed
        summaryRow = sheet.createRow(rowNum++);
        summaryRow.createCell(0).setCellValue("Passed");
        summaryRow.createCell(1).setCellValue(passed);

        // Failed
        summaryRow = sheet.createRow(rowNum++);
        summaryRow.createCell(0).setCellValue("Failed");
        summaryRow.createCell(1).setCellValue(failed);

        // Skipped
        summaryRow = sheet.createRow(rowNum++);
        summaryRow.createCell(0).setCellValue("Skipped");
        summaryRow.createCell(1).setCellValue(skipped);

        rowNum++; // Add empty row before detailed test table

        // ----------- Table Header Section -----------

        String[] headers = {
                "Test ID", "Module Name", "Test Name", "Test Description",
                "Status", "Timestamp", "Date"
        };

        Row headerRow = sheet.createRow(rowNum++);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);

        }

        // ----------- Table Data Section -----------

        for (TestResult result : results) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(result.id);
            row.createCell(1).setCellValue(result.moduleName);
            row.createCell(2).setCellValue(result.testName);
            row.createCell(3).setCellValue(result.testDescription != null ? result.testDescription : "");

            // Apply color based on status
            Cell statusCell = row.createCell(4);
            statusCell.setCellValue(result.status);
            switch (result.status) {
                case "PASS":
                    statusCell.setCellStyle(passStyle);
                    break;
                case "FAIL":
                    statusCell.setCellStyle(failStyle);
                    break;
                case "SKIPPED":
                    statusCell.setCellStyle(skipStyle);
                    break;
            }

            row.createCell(5).setCellValue(result.timestamp);
            row.createCell(6).setCellValue(result.date);
        }

        // Auto-size all columns for better readability
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // ----------- Save File -----------

        try (FileOutputStream out = new FileOutputStream("TestReport_" + DateTimeFormatter.ofPattern("dd-MMM-yyyy_HH-mm-ss").format(LocalDateTime.now()) + ".xlsx")) {
            workbook.write(out);
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
