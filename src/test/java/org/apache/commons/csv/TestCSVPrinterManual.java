package org.apache.commons.csv;

import java.io.*;

public class TestCSVPrinterManual {
    public static void main(String[] args) throws IOException {
        StringWriter out = new StringWriter();
        CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);

        // 注入缺陷的输入
        printer.print("=1+1");
        printer.println();
        printer.print("@SUM(1,2)");
        printer.println();
        printer.print("正常内容");
        printer.println();
        printer.close();

        String result = out.toString();
        System.err.println("实际输出：\n" + result);

        // 检查是否存在公式注入风险
        if (result.contains("=1+1") || result.contains("@SUM")) {
            System.err.println("缺陷触发：CSV 公式注入未防护");
        } else {
            System.out.println("安全");
        }
    }
}