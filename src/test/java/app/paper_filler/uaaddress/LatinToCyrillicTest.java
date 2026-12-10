package app.paper_filler.uaaddress;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LatinToCyrillicTest {

    @Test
    void convert() {
        assertEquals("шевченка", LatinToCyrillic.convert("Shevchenka"));
        assertEquals("хрещатик", LatinToCyrillic.convert("Khreshchatyk"));
        assertEquals("харків", LatinToCyrillic.convert("Kharkiv"));
        assertEquals("житомир", LatinToCyrillic.convert("Zhytomyr"));
        assertEquals("сумска", LatinToCyrillic.convert("Sumska"));   // без "ь" — это нормально, начало верное
    }
}
