package app.paper_filler.uaaddress;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class KeyboardLayoutTest {

    @Test
    void toCyrillic(){
        assertEquals("сумська", KeyboardLayout.toCyrillic("cevcmrf"));
        assertEquals("київ", KeyboardLayout.toCyrillic("rb]d"));
        assertEquals("шевченка", KeyboardLayout.toCyrillic("itdxtyrf"));
        assertEquals("сумська", KeyboardLayout.toCyrillic("CEVCMRF"));
        assertEquals("1-го травня", KeyboardLayout.toCyrillic("1-uj nhfdyz"));
    }
}
