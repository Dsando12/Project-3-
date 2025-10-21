/*
 * Class: CMSC203
 * Instructor: GARY THAI
 * Description: This class is the Junit that enforces a very well tests to varify the
 * public methods of the CryptoManager class, by showing both ciphers are working correctly
 * Due: 10/20/2025
 * Platform/compile: IntelliJ IDEA CE
 * I pledge that I have completed the programming  assignment independently.
 *  I have not copied the code from a student or any source.
 *  I have not given my code to any student.
 *  Print your Name here: David Sandoval
 */
package com.example.cryptomanagerrr;

import org.junit.Test;
import static org.junit.Assert.*;

public class CryptoManagerTestStudent {

    @Test
    public void testIsStringInBounds() {

        assertTrue(CryptoManagerrr.isStringInBounds("HELLO WORLD"));
        assertFalse(CryptoManagerrr.isStringInBounds("Hello World"));
        assertFalse(CryptoManagerrr.isStringInBounds("HELLO~WORLD"));
        assertTrue(CryptoManagerrr.isStringInBounds("0123456789"));
        assertTrue(CryptoManagerrr.isStringInBounds(" !#$%^&*()/:;<=>?@[]_"));
        assertTrue(CryptoManagerrr.isStringInBounds("ABCDEFGHIJKLMNOPQRSTUVWXYZ"));
        assertTrue(CryptoManagerrr.isStringInBounds(" "));
    }

    @Test
    public void testCaesarEncryptionDecryption() {
        String plainText = "HELLO WORLD";
        int key = 5;

        String encryptedText = CryptoManagerrr.caesarEncryption(plainText, key);
        String decryptedText = CryptoManagerrr.caesarDecryption(encryptedText, key);

        assertEquals("Decrypted Caesar text should match original", plainText, decryptedText);

        String edgeText = " ABCXYZ_";
        key = 10;
        encryptedText = CryptoManagerrr.caesarEncryption(edgeText, key);
        decryptedText = CryptoManagerrr.caesarDecryption(encryptedText, key);
        assertEquals("The edge text should match original",edgeText, decryptedText);
        key = 100;
        encryptedText = CryptoManagerrr.caesarEncryption(plainText, key);
        decryptedText = CryptoManagerrr.caesarDecryption(encryptedText, key);
        assertEquals("The large text should match the original", plainText, decryptedText);
    }

    @Test
    public void testCaesarOutOfBoundsKeyWrapsAround() {
        String plainText = "ABC";
        int key = 100;

        String encryptedText = CryptoManagerrr.caesarEncryption(plainText, key);
        String decryptedText = CryptoManagerrr.caesarDecryption(encryptedText, key);

        assertEquals("Caesar cipher should handle large key values", plainText, decryptedText);

        String edge = "XYZ_";
        encryptedText = CryptoManagerrr.caesarEncryption(edge, key);
        decryptedText = CryptoManagerrr.caesarDecryption(encryptedText, key);
        assertEquals("Ceaser cipher with large letts should wrap edge letters", edge,decryptedText);

    }

    @Test
    public void testBellasoEncryptionDecryption() {
        String plain = "CRYPTOGRAPHY";
        String key = "KEY";

        String encryptedText = CryptoManagerrr.bellasoEncryption(plain, key);
        String decryptedText = CryptoManagerrr.bellasoDecryption(encryptedText, key);

        assertEquals("Bellaso decryption should recover original", plain, decryptedText);

        String longText = " HELLO I AM WRITING FROM JAVA";
        String shortKey = "ABC";
        encryptedText = CryptoManagerrr.bellasoEncryption(longText, shortKey);
        decryptedText = CryptoManagerrr.bellasoDecryption(encryptedText, shortKey);
        assertEquals("Bellaso cipher should be shorter than text", longText, decryptedText);

    }

    @Test
    public void testBellasoRepeatingKeyWorksProperly() {
        String plain = "ENCRYPTIONTEST";
        String key = "AB";

        String encryptedText = CryptoManagerrr.bellasoEncryption(plain, key);
        String decryptedText = CryptoManagerrr.bellasoDecryption(encryptedText, key);

        assertEquals("Bellaso cipher should handle repeating keys", plain, decryptedText);

        String smallKey = "X";
        encryptedText = CryptoManagerrr.bellasoEncryption(plain, smallKey);
        decryptedText = CryptoManagerrr.bellasoDecryption(encryptedText, smallKey);
        assertEquals("Bellaso cipher should be a single-letter", plain, decryptedText);

    }
}

