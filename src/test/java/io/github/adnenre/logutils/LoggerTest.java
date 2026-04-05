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
    private final String LS = System.lineSeparator();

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
        assertEquals("[INFO] Test info" + LS, outContent.toString());
    }

    @Test
    public void testSuccess() {
        Logger.success("Test success");
        assertEquals("[SUCCESS] Test success" + LS, outContent.toString());
    }

    @Test
    public void testWarning() {
        Logger.warning("Test warning");
        assertEquals("[WARNING] Test warning" + LS, outContent.toString());
    }

    @Test
    public void testDanger() {
        Logger.danger("Test danger");
        assertEquals("[DANGER] Test danger" + LS, errContent.toString());
    }

    @Test
    public void testPlain() {
        Logger.plain("Plain message");
        assertEquals("Plain message" + LS, outContent.toString());
    }

    @Test
    public void testEmptyLine() {
        Logger.emptyLine();
        assertEquals(LS, outContent.toString());
    }

    @Test
    public void testSeparator() {
        Logger.separator(5, '-');
        assertEquals("-----" + LS, outContent.toString());
    }

    @Test
    public void testBannerDefaultWidth() {
        Logger.banner("Welcome to Log Utils Demo");
        String expected = "==================================================" + LS +
                "=                                                =" + LS +
                "=           Welcome to Log Utils Demo            =" + LS +
                "=                                                =" + LS +
                "==================================================" + LS;
        assertEquals(expected, outContent.toString());
    }

    @Test
    public void testBannerCustomWidth() {
        Logger.banner("Custom Banner", 40, '*');
        String expected = "****************************************" + LS +
                "*                                      *" + LS +
                "*            Custom Banner             *" + LS +
                "*                                      *" + LS +
                "****************************************" + LS;
        assertEquals(expected, outContent.toString());
    }

    @Test
    public void testBannerWithLongTitle() {
        Logger.banner("This title is way too long for this small banner", 20, '+');
        String expected = "++++++++++++++++++++" + LS +
                "+                  +" + LS +
                "+ This title is way+" + LS +
                "+                  +" + LS +
                "++++++++++++++++++++" + LS;
        assertEquals(expected, outContent.toString());
    }

    @Test
    public void testBannerShortTitle() {
        Logger.banner("OK", 10, '#');
        String expected = "##########" + LS +
                "#        #" + LS +
                "#   OK   #" + LS +
                "#        #" + LS +
                "##########" + LS;
        assertEquals(expected, outContent.toString());
    }

    @Test
    public void testBannerMinWidth() {
        Logger.banner("X", 4, '=');
        String expected = "====" + LS +
                "=  =" + LS +
                "= X=" + LS +
                "=  =" + LS +
                "====" + LS;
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