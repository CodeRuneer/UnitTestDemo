package org.apache.commons.csv;

import org.junit.*;
import java.io.*;

public class CSVPrinterTest {

    private StringWriter out;
    private CSVPrinter printer;

    @Before
    public void setUp() throws IOException {
        out = new StringWriter();
        printer = new CSVPrinter(out, CSVFormat.DEFAULT);
    }

    @After
    public void tearDown() throws IOException {
        printer.close();
    }

    @Test
    public void testFormulaInjection() throws IOException {
        printer.print("=1+1");
        printer.println();
        printer.flush();
        String result = out.toString();

        // 期望：不应该出现未转义的公式
        // 但因为有缺陷，这里会失败
        Assert.assertFalse("存在 CSV 公式注入风险", result.contains("=1+1"));
    }

    @Test
    public void testNormalValue() throws IOException {
        printer.print("正常文本");
        printer.println();
        printer.flush();
        Assert.assertTrue(out.toString().contains("正常文本"));
    }
}