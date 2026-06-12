package com.example.dancingkingdom;

public class Constantes {
    public static int criptoClave1(String texto) {
        if (texto == null) return 0;
        int total = 0;
        for (int i = 0; i < texto.length(); i++) {
            total += (int) texto.charAt(i);
        }
        return total;
    }

    public static int criptoClave2(String texto) {
        if (texto == null) return 0;
        texto = minusculasSinAcento(texto);
        String alfabeto = "abcdefghijklmnñopqrstuvwxyz";
        int total = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            int pos = alfabeto.indexOf(c);
            if (pos != -1) {
                total += (pos + 1);
            }
        }
        return total;
    }

    public static int criptoClave3(String texto) {
        if (texto == null) return 0;
        texto = minusculasSinAcento(texto);
        String alfabeto = "abcdefghijklmnñopqrstuvwxyz";
        int resultado = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            int pos = alfabeto.indexOf(c);
            if (pos != -1) {
                if ((i + 1) % 2 != 0) {
                    resultado += pos;
                } else {
                    resultado -= pos;
                }
            }

        }
        return Math.abs(resultado);
    }

    private static String minusculasSinAcento(String texto) {
        texto = texto.toLowerCase();
        texto = texto.replace('á', 'a')
                .replace('é', 'e')
                .replace('í', 'i')
                .replace('ó', 'o')
                .replace('ú', 'u');
        return texto;
    }
}
