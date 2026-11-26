package com.example.vue2holidaybackend;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.iv.RandomIvGenerator;

public class JasyptUtil {
    public static void main(String[] args) {
        StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();

        // 改成你自己的 16 位密钥（每个服务不同）
        encryptor.setPassword("MySecretKey12345");   // ← 改这里
        encryptor.setAlgorithm("PBEWITHHMACSHA512ANDAES_128");
        encryptor.setIvGenerator(new RandomIvGenerator());

        String username = "root";
        String password = "root";

        String encUsername = encryptor.encrypt(username);
        String encPassword = encryptor.encrypt(password);

        System.out.println("username: ENC(" + encUsername + ")");
        System.out.println("password: ENC(" + encPassword + ")");
    }
}