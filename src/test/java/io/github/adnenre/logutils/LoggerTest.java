package io.github.adnenre.logutils;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.*;

public class LoggerTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final ByteArrayOutputStream errContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private final PrintStream originalErr = System.err;

    @Before
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
        System.setErr(new PrintStream(errContent));
        Logger.setColorEnabled(false);
    }

    @After
    public void restoreStreams() {
        System.setOut(originalOut);
        System.setErr(originalErr);
    }

    @Test
    public void testInfo() {
        Logger.info("Test info");
        assertEquals("[INFO] Test info\r\n", outContent.toString());
    }

    @Test
    public void testSuccess() {
        Logger.success("Test success");
        assertEquals("[SUCCESS] Test success\r\n", outContent.toString());
    }

    @Test
    public void testWarning() {
        Logger.warning("Test warning");
        assertEquals("[WARNING] Test warning\r\n", outContent.toString());
    }

    @Test
    public void testDanger() {
        Logger.danger("Test danger");
        assertEquals("[DANGER] Test danger\r\n", errContent.toString());
    }

    @Test
    public void testPlain() {
        Logger.plain("Plain message");
        assertEquals("Plain message\r\n", outContent.toString());
    }

    @Test
    public void testEmptyLine() {
        Logger.emptyLine();
        assertEquals("\r\n", outContent.toString());
    }

    @Test
    public void testSeparator() {
        Logger.separator(5, '-');
        assertEquals("-----\r\n", outContent.toString());
    }

    @Test
    public void testBannerDefaultWidth() {
        Logger.banner("Welcome to Log Utils Demo");
        String expected = "==================================================\r\n" +
                "=                                                =\r\n" +
                "=           Welcome to Log Utils Demo            =\r\n" +
                "=                                                =\r\n" +
                "==================================================\r\n";
        assertEquals(expected, outContent.toString());
    }

    @Test
    public void testBannerCustomWidth() {
        Logger.banner("Custom Banner", 40, '*');
        String expected = "****************************************\r\n" +
                "*                                      *\r\n" +
                "*            Custom Banner             *\r\n" +
                "*                                      *\r\n" +
                "****************************************\r\n";
        assertEquals(expected, outContent.toString());
    }

    @Test
    public void testBannerWithLongTitle() {
        Logger.banner("This title is way too long for this small banner", 20, '+');
        String expected = "++++++++++++++++++++\r\n" +
                "+                  +\r\n" +
                "+ This title is way+\r\n" +
                "+                  +\r\n" +
                "++++++++++++++++++++\r\n";
        assertEquals(expected, outContent.toString());
    }

    @Test
    public void testBannerShortTitle() {
        Logger.banner("OK", 10, '#');
        String expected = "##########\r\n" +
                "#        #\r\n" +
                "#   OK   #\r\n" +
                "#        #\r\n" +
                "##########\r\n";
        assertEquals(expected, outContent.toString());
    }

    @Test
    public void testBannerMinWidth() {
        Logger.banner("X", 4, '=');
        String expected = "====\r\n" +
                "=  =\r\n" +
                "= X=\r\n" +
                "=  =\r\n" +
                "====\r\n";
        assertEquals(expected, outContent.toString());
    }

    @Test
    public void testColorsEnabled() {
        Logger.setColorEnabled(true);
        Logger.info("Colored");
        assertTrue(outContent.toString().contains("\u001B[34m"));
        assertTrue(outContent.toString().contains("\u001B[0m"));
    }

    @Test
    public void testColorsDisabled() {
        Logger.setColorEnabled(false);
        Logger.success("No color");
        assertFalse(outContent.toString().contains("\u001B"));
    }
}