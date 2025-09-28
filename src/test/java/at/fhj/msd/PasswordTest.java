package at.fhj.msd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PasswordTest {
    private Password pw;

    @BeforeEach
    void setup(){
        pw=new Password();
    }
    @Test
    void testAvalidPassword() {
        assertThrows(IllegalArgumentException.class,()->pw.setPw(null));
        assertThrows(IllegalArgumentException.class, ()->pw.setPw("  "));
    }

    @Test
    void checkValidPassword(){
        assertTrue(pw.addPassword("MARIO"));
        assertTrue(pw.addPassword("JUKA"));
        assertTrue(pw.addPassword("BELLE"));
        assertTrue(pw.addPassword("JOLIE"));
        assertTrue(pw.addPassword("mario"));
    }
    void checkInvalidPassword(){
        assertFalse(pw.addPassword("asda"));
        assertFalse(pw.addPassword("marios"));
    }
}
