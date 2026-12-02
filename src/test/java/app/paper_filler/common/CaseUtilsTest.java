package app.paper_filler.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CaseUtilsTest {

    @Test
    void capitalize(){
        assertEquals("Kowalski", CaseUtils.capitalize("KOWALSKI"));
        assertEquals("Kowalski", CaseUtils.capitalize("kowalski"));
        assertEquals("Anna-Maria", CaseUtils.capitalize("ANNA-MARIA"));
        assertEquals("Kostki-Napierskiego",CaseUtils.capitalize("kostki-napierskiego"));
        assertEquals("McDonalds", CaseUtils.capitalize("McDonalds"));
        assertNull(CaseUtils.capitalize(null
        ));
    }

}