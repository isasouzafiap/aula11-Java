package br.com.fiap.main;

public class ManipulaString {
    public static void main(String[] args) {
        String frase = "O rato roeu a roupa do rei de Roma";
        System.out.println(frase);
        System.out.println(frase.length());
        System.out.println(frase.toUpperCase()); //tudo maiúcula
        System.out.println(frase.toLowerCase()); //tudo minúsculo
        System.out.println(frase.substring(30, 34)); //aparecer na tela de tal caractere ate outro
        System.out.println(frase.replace("do rei", "da rainha")); //trocar um pelo outro
    }
}