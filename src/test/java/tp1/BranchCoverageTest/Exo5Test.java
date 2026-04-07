package tp1.BranchCoverageTest;



import org.junit.jupiter.api.Test;
import org.example.tp1.RomanNumeral;

import static org.junit.jupiter.api.Assertions.*;

public class Exo5Test {

    @Test
    void roman1(){
        assertEquals("I",RomanNumeral.toRoman(1));
    }

    @Test
    void roman3999(){
        assertEquals("MMMCMXCIX",RomanNumeral.toRoman(3999));
    }
}