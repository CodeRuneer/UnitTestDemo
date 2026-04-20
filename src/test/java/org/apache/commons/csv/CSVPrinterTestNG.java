package org.apache.commons.csv;

import org.testng.annotations.*;
import java.io.*;

public class CSVPrinterTestNG {

    @DataProvider(name = "injectionData")
    public Object[][] provideData() {
        return new Object[][]{
                {"=1+1"},
                {"@SUM(1,2)"},
                {"-10"},
                {"+hello"}
        };
    }

    @Test(dataProvider = "injectionData")
    public void testFormulaInjection(String input) throws IOException {
        StringWriter out = new StringWriter();
        CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT);
        printer.print(input);
        printer.println();
        printer.flush();
        String result = out.toString();

        // 期望不应包含原始公式字符（缺陷会暴露）
        assert !result.contains(input) : "缺陷：公式注入未防护，输入=" + input;
        printer.close();
    }
}