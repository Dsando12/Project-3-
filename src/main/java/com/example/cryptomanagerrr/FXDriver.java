package com.example.cryptomanagerrr;


import static org.junit.Assert.*;
import org.junit.Test;

public class FXDriver{

    @Test
    public void testIsStringInBounds(){
        assertTrue(CryptoManagerrr.isStringInBounds("HELLO"));
        assertFalse(CryptoManagerrr.isStringInBounds("hello"));
    }
    @Test
    public void testCaesarEncryptionDecryption(){
        String plain = "HELLO WORLD";
        String encrypted = CryptoManagerrr.caesarEncryption(plain,3);
        String decrypted = CryptoManagerrr.caesarDecryption(encrypted,3);
        assertEquals(plain, decrypted);
    }

    @Test
    public void testBellasoEncryptionDecryption(){
        String plain = " CRYTOGRAPHY";
        String key = "KEY";
        String encrypted = CryptoManagerrr.bellasoEncryption(plain,key);
        String decrypted = CryptoManagerrr.bellasoDecryption(encrypted, key);
        assertEquals(plain, decrypted);
    }
}
