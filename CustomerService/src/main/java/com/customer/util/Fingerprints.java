package com.customer.util;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class Fingerprints {

    private Fingerprints() {
        // Private constructor to prevent instantiation
    }

    public static String customerCreate(String firstName, String lastName, String email, String address, String phone) {
        String s = (firstName == null ? "" : firstName.trim().toLowerCase()) + "|" +
                   (lastName == null ? "" : lastName.trim().toLowerCase()) + "|" +
                   (email == null ? "" : email.trim().toLowerCase()) + "|" +
                   (address == null ? "" : address.trim().toLowerCase()) + "|" +
                   (phone == null ? "" : phone.trim());
        return sha256(s);
        
    }

    private static String sha256(String s) {
        try{
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(s.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash)
                hexString.append(String.format("%02x", b));
            return hexString.toString();

        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
