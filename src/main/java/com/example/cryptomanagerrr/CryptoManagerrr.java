/*
 * Class: CMSC203
 * Instructor: GARY THAI
 * Description: This is the class where all methods come in one to rollout how both ciphers are going to work in this program
 * by using ASCII
 * Due: 10/20/2025
 * Platform/compile: IntelliJ IDEA CE
 * I pledge that I have completed the programming  assignment independently.
 *  I have not copied the code from a student or any source.
 *  I have not given my code to any student.
 *  Print your Name here: David Sandoval
 */
package com.example.cryptomanagerrr;


public class CryptoManagerrr {
    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;

    /**
     * This is where ASCII can check if the stirng is in the bounds
     * @param plainText is the string I am testing
     * @return true if all responses are within bounds, anything else is false
     */
    public static boolean isStringInBounds (String plainText) {
        for(int num =0; num< plainText.length(); num++){
            char chars = plainText.charAt(num);
            if(chars < LOWER_RANGE || chars > UPPER_RANGE) {
                return false;
            }

        }
        return true;
    }

    /**
     * This is the beginning of the Ceaser Cipher
     * @param plainText uppercase string is set
     * @param key integer is set to the offset
     * @return the string message is written for out of bounds
     */
    public static String caesarEncryption(String plainText, int key){
        if (!isStringInBounds(plainText)){
            return "The selected string is not in bounds.";
        }
        StringBuilder encrypted = new StringBuilder();
        key = key % RANGE;
        for (int num_two = 0; num_two < plainText.length();num_two++){
            char chars = plainText.charAt(num_two);
            int next = chars + key;

            if (next > UPPER_RANGE) {
                next = LOWER_RANGE + (next-UPPER_RANGE -1);
            }
            encrypted.append((char)next);
        }
        return encrypted.toString();
    }

    /**
     * Decrypting the Caesar cipher string
     * @param encryptedText the encrypted string to be decrypted
     * @param key is the integer to be used for the encryption
     * @return the plain text is returned
     */

    public static String caesarDecryption(String encryptedText, int key) {
        if (!isStringInBounds(encryptedText)) {
            return "The selected string is not in bounds";
        }
        StringBuilder decrypted = new StringBuilder();
            key = key % RANGE;
        for (int num_three = 0; num_three < encryptedText.length(); num_three++) {
            char chars = encryptedText.charAt(num_three);
            int next = chars - key;

            if (next <LOWER_RANGE) {
                next = UPPER_RANGE -(LOWER_RANGE - next - 1);
        }

            decrypted.append((char) next);
        }
        return decrypted.toString();
    }

    /**
     * The beginning of the Bellaso Cipher
     * @param plainText uppercase string to be encrypted
     * @param bellasoStr is the sting that brings in the special character
     * @return the encrypted string to when there is an error
     */
    public static String bellasoEncryption (String plainText, String bellasoStr){
        if(!isStringInBounds(plainText)) {
            return "The selected string is not in bounds.";
        }
        StringBuilder encrypted = new StringBuilder();

        for(int num_four =0; num_four< plainText.length(); num_four++){
            char plainChar = plainText.charAt(num_four);
            char keyChar = bellasoStr.charAt(num_four % bellasoStr.length());

            int next = plainChar + keyChar;

            while( next > UPPER_RANGE) {
                next -= RANGE;
            }
            encrypted.append((char) next);
        }
        return encrypted.toString();

    }

    /**
     * The decryption string of the Bellaso Cipher
     * @param encryptedText the encrypted string to be decrypted
     * @param bellasoStr is the integer to be used for the encryption
     * @return the plain text is returned
     */
    public static String bellasoDecryption(String encryptedText, String bellasoStr){
        if (!isStringInBounds(encryptedText)){
            return "The selected string is not in bounds.";
        }

        StringBuilder decrypted = new StringBuilder();

        for (int num_five = 0; num_five < encryptedText.length(); num_five++) {
            char encryptedChar = encryptedText.charAt(num_five);
            char keyChar = bellasoStr.charAt(num_five % bellasoStr.length());
            int next = encryptedChar - keyChar;

            while (next < LOWER_RANGE){
                next += RANGE;
            }
            decrypted.append((char)next);
        }
        return decrypted.toString();
    }
}
